package ir.negahdar.heli.program;

import ir.negahdar.heli.common.exception.ResourceNotFoundException;
import ir.negahdar.heli.component.ComponentService;
import ir.negahdar.heli.unititem.AssetService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class AdSbRecordServiceImpl implements AdSbRecordService {

    private final AdSbRecordRepository adSbRecordRepository;
    private final AssetService assetService;
    private final ComponentService componentService;

    public AdSbRecordServiceImpl(AdSbRecordRepository adSbRecordRepository,
                                 AssetService assetService,
                                 ComponentService componentService) {
        this.adSbRecordRepository = adSbRecordRepository;
        this.assetService = assetService;
        this.componentService = componentService;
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
        return toDto(adSbRecordRepository.save(record));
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
