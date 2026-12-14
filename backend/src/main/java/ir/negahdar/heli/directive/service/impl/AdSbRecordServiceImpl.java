package ir.negahdar.heli.directive.service.impl;

import ir.negahdar.heli.common.exception.ResourceNotFoundException;
import ir.negahdar.heli.component.service.ComponentService;
import ir.negahdar.heli.directive.model.AdSbRecord;
import ir.negahdar.heli.directive.model.AdSbRecordDto;
import ir.negahdar.heli.directive.model.AdSbRecordRequest;
import ir.negahdar.heli.directive.model.AdSbStatus;
import ir.negahdar.heli.directive.model.AdSbType;
import ir.negahdar.heli.directive.repository.AdSbRecordRepository;
import ir.negahdar.heli.directive.service.AdSbRecordService;
import ir.negahdar.heli.program.service.ProgramService;
import ir.negahdar.heli.asset.service.AssetService;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AdSbRecordServiceImpl implements AdSbRecordService {

    private final AdSbRecordRepository adSbRecordRepository;
    private final AssetService assetService;
    private final ComponentService componentService;
    private final ProgramService programService;

    public AdSbRecordServiceImpl(AdSbRecordRepository adSbRecordRepository,
                                 AssetService assetService,
                                 ComponentService componentService,
                                 ProgramService programService) {
        this.adSbRecordRepository = adSbRecordRepository;
        this.assetService = assetService;
        this.componentService = componentService;
        this.programService = programService;
    }

    @Override
    @Transactional(readOnly = true)
    public List<AdSbRecordDto> list(Long assetId) {
        List<AdSbRecord> records = assetId != null
                ? adSbRecordRepository.findByAssetId(assetId)
                : adSbRecordRepository.findAll();
        return records.stream().map(this::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public AdSbRecordDto getById(Long id) {
        return toDto(findById(id));
    }

    @Override
    public AdSbRecordDto create(AdSbRecordRequest request) {
        AdSbRecord record = new AdSbRecord();
        apply(record, request);
        record.setCreatedAt(LocalDateTime.now());
        AdSbRecord saved = adSbRecordRepository.save(record);
        linkImpliedRecords(saved);
        return toDto(saved);
    }

    /**
     * A directive implies the record the standard requires: a SOF/ASAM that
     * needs recurring inspection creates a -18 inspection entry; an MWO
     * creates a -5 modification entry. Compliance itself is still tracked
     * on the -18 / -5 record (never on both a -15 and a -5-1).
     */
    private void linkImpliedRecords(AdSbRecord record) {
        if (record.getAsset() == null) {
            return;
        }
        Long assetId = record.getAsset().getId();
        if (record.getType() == AdSbType.SOF || record.getType() == AdSbType.ASAM) {
            String description = record.getReferenceNumber();
            if (record.getApplicability() != null && !record.getApplicability().isBlank()) {
                description += " — " + record.getApplicability();
            }
            programService.createInspectionForDirective(assetId, record.getTitle(),
                    description, record.getDueDate());
        } else if (record.getType() == AdSbType.MWO) {
            programService.createModificationForDirective(assetId, record.getReferenceNumber(),
                    record.getTitle(), record.getReferenceNumber());
        }
    }

    @Override
    public AdSbRecordDto update(Long id, AdSbRecordRequest request) {
        AdSbRecord record = findById(id);
        apply(record, request);
        return toDto(adSbRecordRepository.save(record));
    }

    private void apply(AdSbRecord record, AdSbRecordRequest request) {
        record.setAsset(request.assetId() == null ? null : assetService.findById(request.assetId()));
        record.setPart(request.partId() == null ? null : componentService.findPartById(request.partId()));
        record.setReferenceNumber(request.referenceNumber());
        record.setTitle(request.title());
        record.setType(request.type());
        record.setApplicability(request.applicability());
        record.setDueDate(request.dueDate());
        record.setStatus(request.status() == null ? AdSbStatus.PENDING : request.status());
    }

    private AdSbRecord findById(Long id) {
        return adSbRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Directive not found: " + id));
    }

    private AdSbRecordDto toDto(AdSbRecord r) {
        return new AdSbRecordDto(r.getId(),
                r.getAsset() == null ? null : r.getAsset().getId(),
                r.getAsset() == null ? null : r.getAsset().getCode(),
                r.getPart() == null ? null : r.getPart().getId(),
                r.getPart() == null ? null : r.getPart().getSerialNumber(),
                r.getReferenceNumber(), r.getTitle(), r.getType(),
                r.getApplicability(), r.getDueDate(), r.getStatus());
    }
}
