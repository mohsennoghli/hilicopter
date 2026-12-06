package ir.negahdar.heli.defect.service.impl;

import ir.negahdar.heli.common.exception.InvalidStateException;
import ir.negahdar.heli.common.exception.ResourceNotFoundException;
import ir.negahdar.heli.defect.model.Defect;
import ir.negahdar.heli.defect.model.DefectDto;
import ir.negahdar.heli.defect.model.DefectRequest;
import ir.negahdar.heli.defect.model.DefectStatus;
import ir.negahdar.heli.defect.model.Form13Record;
import ir.negahdar.heli.defect.model.Form13RecordDto;
import ir.negahdar.heli.defect.model.Form13Status;
import ir.negahdar.heli.defect.repository.DefectRepository;
import ir.negahdar.heli.defect.repository.Form13RecordRepository;
import ir.negahdar.heli.defect.service.DefectService;
import ir.negahdar.heli.defect.service.Form13Service;
import ir.negahdar.heli.unititem.model.Asset;
import ir.negahdar.heli.unititem.service.AssetService;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class Form13ServiceImpl implements Form13Service {

    private final Form13RecordRepository form13RecordRepository;
    private final DefectRepository defectRepository;
    private final DefectService defectService;
    private final AssetService assetService;

    public Form13ServiceImpl(Form13RecordRepository form13RecordRepository,
                             DefectRepository defectRepository,
                             DefectService defectService,
                             AssetService assetService) {
        this.form13RecordRepository = form13RecordRepository;
        this.defectRepository = defectRepository;
        this.defectService = defectService;
        this.assetService = assetService;
    }

    @Override
    @Transactional
    public Form13RecordDto getOrCreateOpen(Long assetId) {
        Asset asset = assetService.findById(assetId);
        Form13Record record = form13RecordRepository
                .findFirstByAssetIdAndStatusOrderByIdDesc(assetId, Form13Status.OPEN)
                .orElseGet(() -> newRecord(asset, null));
        return toDto(record);
    }

    @Override
    public List<Form13RecordDto> listOpenByAsset(Long assetId) {
        assetService.findById(assetId);
        return form13RecordRepository
                .findByAssetIdAndStatusOrderByIdDesc(assetId, Form13Status.OPEN)
                .stream().map(this::toDto).toList();
    }

    @Override
    public List<Form13RecordDto> listAll(Form13Status status) {
        List<Form13Record> records = status == null
                ? form13RecordRepository.findAllByOrderByIdDesc()
                : form13RecordRepository.findByStatusOrderByIdDesc(status);
        return records.stream().map(this::toDto).toList();
    }

    @Override
    public Form13RecordDto getById(Long id) {
        return toDto(findRecord(id));
    }

    @Override
    @Transactional
    public Form13RecordDto openNew(Long assetId, String remarks) {
        Asset asset = assetService.findById(assetId);
        form13RecordRepository
                .findFirstByAssetIdAndStatusOrderByIdDesc(assetId, Form13Status.OPEN)
                .ifPresent(open -> {
                    throw new InvalidStateException("Asset already has an open Form 13 #"
                            + open.getId() + "; carry-forward opens the next one.");
                });
        return toDto(newRecord(asset, remarks));
    }

    @Override
    @Transactional
    public List<DefectDto> addDefects(Long form13Id, List<DefectRequest> requests) {
        Form13Record record = findRecord(form13Id);
        if (record.getStatus() != Form13Status.OPEN) {
            throw new InvalidStateException("Defects can only be added to an OPEN Form 13: " + form13Id);
        }
        // New defects always go to the NEWEST open -13; an older winding-down
        // record takes no new defects.
        Form13Record newest = form13RecordRepository
                .findFirstByAssetIdAndStatusOrderByIdDesc(record.getAsset().getId(), Form13Status.OPEN)
                .orElse(null);
        if (newest == null || !newest.getId().equals(record.getId())) {
            throw new InvalidStateException("New defects go to the newest open Form 13"
                    + (newest == null ? "" : " #" + newest.getId()) + ".");
        }
        if (requests == null || requests.isEmpty()) {
            throw new IllegalArgumentException("At least one defect is required to add to Form -13.");
        }
        List<DefectDto> created = new ArrayList<>();
        for (DefectRequest request : requests) {
            if (request.assetId() == null || !request.assetId().equals(record.getAsset().getId())) {
                throw new InvalidStateException("Every defect added to Form 13 #" + form13Id
                        + " must belong to its aircraft.");
            }
            // DefectService.create attaches the defect to the newest open
            // -13 — which is this record, verified above — and runs the
            // same validation, Fault Information Block defaults and
            // 3-times check as a single create.
            created.add(defectService.create(request));
        }
        return created;
    }

    @Override
    @Transactional
    public Form13RecordDto close(Long id) {
        Form13Record record = findRecord(id);
        if (record.getStatus() == Form13Status.CLOSED) {
            throw new InvalidStateException("Form 13 #" + id + " is already closed.");
        }
        List<Defect> defects = defectRepository.findByForm13IdOrderByIdAsc(id);
        List<Defect> undispositioned = defects.stream()
                .filter(d -> d.getStatus() == DefectStatus.OPEN
                        || d.getStatus() == DefectStatus.IN_PROGRESS
                        || d.getStatus() == DefectStatus.DEFERRED)
                .toList();
        if (!undispositioned.isEmpty()) {
            String names = undispositioned.stream()
                    .map(d -> "#" + d.getId() + " '" + d.getTitle() + "'")
                    .collect(Collectors.joining("; "));
            throw new InvalidStateException("Form 13 #" + id + " cannot be closed: "
                    + undispositioned.size() + " defect(s) still open: " + names
                    + ". Disposition each defect first (correct via work order, "
                    + "transfer to -14, or carry forward to the next Form 13).");
        }
        // Close moves no defect: corrected and transferred defects stay in
        // this record's history; carried-forward defects already live on
        // the next -13 through their replacements.
        record.setStatus(Form13Status.CLOSED);
        record.setClosedDate(LocalDate.now());
        return toDto(form13RecordRepository.save(record));
    }

    private Form13Record newRecord(Asset asset, String remarks) {
        Form13Record record = new Form13Record();
        record.setAsset(asset);
        record.setStatus(Form13Status.OPEN);
        record.setOpenedDate(LocalDate.now());
        record.setRemarks(remarks);
        record.setCreatedAt(LocalDateTime.now());
        return form13RecordRepository.save(record);
    }

    private Form13Record findRecord(Long id) {
        return form13RecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Form 13 not found: " + id));
    }

    private Form13RecordDto toDto(Form13Record record) {
        List<DefectDto> defects = defectRepository.findByForm13IdOrderByIdAsc(record.getId())
                .stream().map(DefectDto::from).toList();
        return Form13RecordDto.from(record, defects);
    }
}
