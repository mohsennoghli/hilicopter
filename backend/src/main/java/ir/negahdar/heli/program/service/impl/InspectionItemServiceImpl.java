package ir.negahdar.heli.program.service.impl;

import ir.negahdar.heli.common.exception.InvalidStateException;
import ir.negahdar.heli.common.exception.ResourceNotFoundException;
import ir.negahdar.heli.program.model.Inspection;
import ir.negahdar.heli.program.model.InspectionItem;
import ir.negahdar.heli.program.model.InspectionItemDto;
import ir.negahdar.heli.program.model.InspectionItemRequest;
import ir.negahdar.heli.reference.model.Reference;
import ir.negahdar.heli.program.repository.InspectionItemRepository;
import ir.negahdar.heli.program.repository.InspectionRepository;
import ir.negahdar.heli.program.repository.InspectionTemplateRepository;
import ir.negahdar.heli.reference.repository.ReferenceRepository;
import ir.negahdar.heli.program.service.InspectionItemService;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class InspectionItemServiceImpl implements InspectionItemService {

    private final InspectionItemRepository inspectionItemRepository;
    private final ReferenceRepository referenceRepository;
    private final InspectionRepository inspectionRepository;
    private final InspectionTemplateRepository inspectionTemplateRepository;

    public InspectionItemServiceImpl(InspectionItemRepository inspectionItemRepository,
                                     ReferenceRepository referenceRepository,
                                     InspectionRepository inspectionRepository,
                                     InspectionTemplateRepository inspectionTemplateRepository) {
        this.inspectionItemRepository = inspectionItemRepository;
        this.referenceRepository = referenceRepository;
        this.inspectionRepository = inspectionRepository;
        this.inspectionTemplateRepository = inspectionTemplateRepository;
    }

    @Override
    public List<InspectionItemDto> listInspectionItems() {
        return inspectionItemRepository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    @Transactional
    public InspectionItemDto createInspectionItem(InspectionItemRequest request) {
        InspectionItem item = new InspectionItem();
        apply(item, request);
        item.setCreatedAt(LocalDateTime.now());
        return toDto(inspectionItemRepository.save(item));
    }

    @Override
    @Transactional
    public InspectionItemDto updateInspectionItem(Long id, InspectionItemRequest request) {
        InspectionItem item = inspectionItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inspection item not found: " + id));
        apply(item, request);
        return toDto(inspectionItemRepository.save(item));
    }

    @Override
    @Transactional
    public void deleteInspectionItem(Long id) {
        InspectionItem item = inspectionItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inspection item not found: " + id));
        List<String> usedBy = new ArrayList<>();
        if (inspectionRepository.existsByInspectionItemId(id)) {
            usedBy.add("inspection(s)");
        }
        if (inspectionTemplateRepository.existsByInspectionItemId(id)) {
            usedBy.add("inspection template(s)");
        }
        if (!usedBy.isEmpty()) {
            throw new InvalidStateException("Inspection item is used by "
                    + String.join(" and ", usedBy) + "; remove those first.");
        }
        inspectionItemRepository.delete(item);
    }

    private void apply(InspectionItem item, InspectionItemRequest request) {
        item.setDescription(request.description().trim());
        item.setReference(resolveReference(request.referenceCode()));
        item.setFrequencyHours(request.frequencyHours());
        item.setFrequencyDays(request.frequencyDays());
        item.setFrequencyWeek(request.frequencyWeek());
        item.setFrequencyMonth(request.frequencyMonth());
        item.setFrequencyYear(request.frequencyYear());
    }

    private Reference resolveReference(String referenceCode) {
        if (referenceCode == null || referenceCode.isBlank()) {
            return null;
        }
        return referenceRepository.findByReferenceCode(referenceCode.trim())
                .orElseThrow(() -> new ResourceNotFoundException("Reference not found: " + referenceCode.trim()));
    }

    private InspectionItemDto toDto(InspectionItem i) {
        return new InspectionItemDto(i.getId(), i.getDescription(),
                i.getReference() == null ? null : i.getReference().getReferenceCode(),
                i.getReference() == null ? null : i.getReference().getId(),
                i.getFrequencyHours(), i.getFrequencyDays(), i.getFrequencyWeek(),
                i.getFrequencyMonth(), i.getFrequencyYear());
    }
}
