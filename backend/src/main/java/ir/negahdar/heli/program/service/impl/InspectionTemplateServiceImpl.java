package ir.negahdar.heli.program.service.impl;

import ir.negahdar.heli.common.exception.InvalidStateException;
import ir.negahdar.heli.common.exception.ResourceNotFoundException;
import ir.negahdar.heli.program.model.Inspection;
import ir.negahdar.heli.program.model.InspectionItem;
import ir.negahdar.heli.program.model.InspectionStatus;
import ir.negahdar.heli.program.model.InspectionTemplate;
import ir.negahdar.heli.program.model.InspectionTemplateDto;
import ir.negahdar.heli.program.model.InspectionTemplateRequest;
import ir.negahdar.heli.program.model.Reference;
import ir.negahdar.heli.program.model.TemplateApplyResult;
import ir.negahdar.heli.program.repository.InspectionItemRepository;
import ir.negahdar.heli.program.repository.InspectionRepository;
import ir.negahdar.heli.program.repository.InspectionTemplateRepository;
import ir.negahdar.heli.program.repository.ReferenceRepository;
import ir.negahdar.heli.program.service.InspectionTemplateService;
import ir.negahdar.heli.unititem.model.Asset;
import ir.negahdar.heli.unititem.service.AssetService;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class InspectionTemplateServiceImpl implements InspectionTemplateService {

    private final InspectionTemplateRepository inspectionTemplateRepository;
    private final InspectionItemRepository inspectionItemRepository;
    private final ReferenceRepository referenceRepository;
    private final InspectionRepository inspectionRepository;
    private final AssetService assetService;

    public InspectionTemplateServiceImpl(InspectionTemplateRepository inspectionTemplateRepository,
                                         InspectionItemRepository inspectionItemRepository,
                                         ReferenceRepository referenceRepository,
                                         InspectionRepository inspectionRepository,
                                         AssetService assetService) {
        this.inspectionTemplateRepository = inspectionTemplateRepository;
        this.inspectionItemRepository = inspectionItemRepository;
        this.referenceRepository = referenceRepository;
        this.inspectionRepository = inspectionRepository;
        this.assetService = assetService;
    }

    @Override
    public List<InspectionTemplateDto> listInspectionTemplates(String helicopterModel) {
        List<InspectionTemplate> templates = helicopterModel == null || helicopterModel.isBlank()
                ? inspectionTemplateRepository.findAll()
                : inspectionTemplateRepository.findByHelicopterModel(helicopterModel.trim());
        return templates.stream().map(this::toDto).toList();
    }

    @Override
    @Transactional
    public InspectionTemplateDto createInspectionTemplate(InspectionTemplateRequest request) {
        InspectionItem item = findItem(request.inspectionItemId());
        String model = request.helicopterModel().trim();
        if (inspectionTemplateRepository.findByHelicopterModelAndInspectionItemId(model, item.getId()).isPresent()) {
            throw new InvalidStateException("A template for model " + model + " and this inspection item already exists.");
        }
        InspectionTemplate template = new InspectionTemplate();
        template.setHelicopterModel(model);
        template.setInspectionItem(item);
        apply(template, request, item);
        template.setCreatedAt(LocalDateTime.now());
        return toDto(inspectionTemplateRepository.save(template));
    }

    @Override
    @Transactional
    public InspectionTemplateDto updateInspectionTemplate(Long id, InspectionTemplateRequest request) {
        InspectionTemplate template = inspectionTemplateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inspection template not found: " + id));
        InspectionItem item = findItem(request.inspectionItemId());
        String model = request.helicopterModel().trim();
        inspectionTemplateRepository.findByHelicopterModelAndInspectionItemId(model, item.getId())
                .filter(other -> !other.getId().equals(id))
                .ifPresent(other -> {
                    throw new InvalidStateException("A template for model " + model + " and this inspection item already exists.");
                });
        template.setHelicopterModel(model);
        template.setInspectionItem(item);
        apply(template, request, item);
        return toDto(inspectionTemplateRepository.save(template));
    }

    @Override
    @Transactional
    public void deleteInspectionTemplate(Long id) {
        InspectionTemplate template = inspectionTemplateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inspection template not found: " + id));
        inspectionTemplateRepository.delete(template);
    }

    @Override
    @Transactional
    public TemplateApplyResult applyToAsset(Long templateId, Long assetId) {
        InspectionTemplate template = inspectionTemplateRepository.findById(templateId)
                .orElseThrow(() -> new ResourceNotFoundException("Inspection template not found: " + templateId));
        Asset asset = assetService.findById(assetId);
        InspectionItem item = template.getInspectionItem();
        if (inspectionRepository.existsByAssetIdAndInspectionItemId(asset.getId(), item.getId())) {
            return new TemplateApplyResult(0, 1);
        }
        Inspection inspection = new Inspection();
        inspection.setAsset(asset);
        inspection.setInspectionItem(item);
        inspection.setTitle(item.getDescription());
        inspection.setDescription(item.getDescription());
        inspection.setReference(template.getReference());
        inspection.setIntervalHours(template.getFrequencyHours());
        inspection.setIntervalDays(template.getFrequencyDays());
        inspection.setFrequencyWeek(template.getFrequencyWeek());
        inspection.setFrequencyMonth(template.getFrequencyMonth());
        inspection.setFrequencyYear(template.getFrequencyYear());
        inspection.setStatus(InspectionStatus.ACTIVE);
        inspection.setCreatedAt(LocalDateTime.now());
        inspectionRepository.save(inspection);
        return new TemplateApplyResult(1, 0);
    }

    /**
     * Frequency/reference come from the template row; a blank value falls
     * back to the inspection item, so a template only stores overrides.
     */
    private void apply(InspectionTemplate template, InspectionTemplateRequest request, InspectionItem item) {
        template.setReference(resolveReference(request.referenceCode(), item));
        template.setFrequencyHours(request.frequencyHours() == null ? item.getFrequencyHours() : request.frequencyHours());
        template.setFrequencyDays(request.frequencyDays() == null ? item.getFrequencyDays() : request.frequencyDays());
        template.setFrequencyWeek(request.frequencyWeek() == null ? item.getFrequencyWeek() : request.frequencyWeek());
        template.setFrequencyMonth(request.frequencyMonth() == null ? item.getFrequencyMonth() : request.frequencyMonth());
        template.setFrequencyYear(request.frequencyYear() == null ? item.getFrequencyYear() : request.frequencyYear());
    }

    private Reference resolveReference(String referenceCode, InspectionItem item) {
        if (referenceCode == null || referenceCode.isBlank()) {
            return item.getReference();
        }
        return referenceRepository.findByReferenceCode(referenceCode.trim())
                .orElseThrow(() -> new ResourceNotFoundException("Reference not found: " + referenceCode.trim()));
    }

    private InspectionItem findItem(Long inspectionItemId) {
        return inspectionItemRepository.findById(inspectionItemId)
                .orElseThrow(() -> new ResourceNotFoundException("Inspection item not found: " + inspectionItemId));
    }

    private InspectionTemplateDto toDto(InspectionTemplate t) {
        return new InspectionTemplateDto(t.getId(), t.getHelicopterModel(),
                t.getInspectionItem().getId(), t.getInspectionItem().getDescription(),
                t.getReference() == null ? null : t.getReference().getReferenceCode(),
                t.getReference() == null ? null : t.getReference().getId(),
                t.getFrequencyHours(), t.getFrequencyDays(), t.getFrequencyWeek(),
                t.getFrequencyMonth(), t.getFrequencyYear());
    }
}
