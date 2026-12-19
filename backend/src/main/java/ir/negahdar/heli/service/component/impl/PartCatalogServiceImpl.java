package ir.negahdar.heli.service.component.impl;

import ir.negahdar.heli.exception.common.InvalidStateException;
import ir.negahdar.heli.exception.common.ResourceNotFoundException;
import ir.negahdar.heli.model.component.PartCatalogItem;
import ir.negahdar.heli.model.component.PartCatalogItemDto;
import ir.negahdar.heli.model.component.PartCatalogItemRequest;
import ir.negahdar.heli.model.reference.AircraftType;
import ir.negahdar.heli.repository.component.PartCatalogItemRepository;
import ir.negahdar.heli.repository.reference.AircraftTypeRepository;
import ir.negahdar.heli.service.component.PartCatalogService;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PartCatalogServiceImpl implements PartCatalogService {

    private final PartCatalogItemRepository partCatalogItemRepository;
    private final AircraftTypeRepository aircraftTypeRepository;

    public PartCatalogServiceImpl(PartCatalogItemRepository partCatalogItemRepository,
                                  AircraftTypeRepository aircraftTypeRepository) {
        this.partCatalogItemRepository = partCatalogItemRepository;
        this.aircraftTypeRepository = aircraftTypeRepository;
    }

    @Override
    public List<PartCatalogItemDto> listPartCatalog(String typeCode, String typeName) {
        String code = typeCode;
        if ((code == null || code.isBlank()) && typeName != null && !typeName.isBlank()) {
            code = aircraftTypeRepository.findByName(typeName.trim())
                    .map(AircraftType::getCode).orElse(null);
            if (code == null) {
                return List.of();
            }
        }
        List<PartCatalogItem> items = code == null || code.isBlank()
                ? partCatalogItemRepository.findAllByOrderByAircraftTypeCodeAscPartNumberAsc()
                : partCatalogItemRepository.findByAircraftTypeCodeOrderByPartNumberAsc(code.trim());
        return items.stream().map(this::toDto).toList();
    }

    @Override
    @Transactional
    public PartCatalogItemDto createPartCatalogItem(PartCatalogItemRequest request) {
        checkTypeAndUnique(null, request);
        PartCatalogItem item = new PartCatalogItem();
        apply(item, request);
        return toDto(partCatalogItemRepository.save(item));
    }

    @Override
    @Transactional
    public PartCatalogItemDto updatePartCatalogItem(Long id, PartCatalogItemRequest request) {
        PartCatalogItem item = find(id);
        checkTypeAndUnique(id, request);
        apply(item, request);
        return toDto(partCatalogItemRepository.save(item));
    }

    @Override
    @Transactional
    public void deletePartCatalogItem(Long id) {
        partCatalogItemRepository.delete(find(id));
    }

    private PartCatalogItem find(Long id) {
        return partCatalogItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Part catalog item not found: " + id));
    }

    private void checkTypeAndUnique(Long selfId, PartCatalogItemRequest request) {
        aircraftTypeRepository.findByCode(request.aircraftTypeCode().trim())
                .orElseThrow(() -> new InvalidStateException(
                        "Aircraft type (Modreska code) not found: "
                                + request.aircraftTypeCode()));
        partCatalogItemRepository.findByAircraftTypeCodeAndPartNumber(
                        request.aircraftTypeCode().trim(), request.partNumber().trim())
                .filter(i -> !i.getId().equals(selfId))
                .ifPresent(i -> {
                    throw new InvalidStateException(
                            "Part number already exists in the bank for this type: "
                                    + request.partNumber());
                });
    }

    private String blankToNull(String v) {
        return v == null || v.isBlank() ? null : v.trim();
    }

    private void apply(PartCatalogItem item, PartCatalogItemRequest request) {
        item.setAircraftTypeCode(request.aircraftTypeCode().trim());
        item.setPartNumber(request.partNumber().trim());
        item.setNomenclature(request.nomenclature().trim());
        item.setManufacturer(request.manufacturer() == null
                || request.manufacturer().isBlank() ? null : request.manufacturer().trim());
        item.setLifeLimitHours(request.lifeLimitHours());
        item.setLifeLimitCycles(request.lifeLimitCycles());
        item.setAssemblyName(blankToNull(request.assemblyName()));
        item.setPosition(blankToNull(request.position()));
    }

    private PartCatalogItemDto toDto(PartCatalogItem i) {
        String typeName = aircraftTypeRepository.findByCode(i.getAircraftTypeCode())
                .map(AircraftType::getName).orElse(null);
        return new PartCatalogItemDto(i.getId(), i.getAircraftTypeCode(), typeName,
                i.getPartNumber(), i.getNomenclature(), i.getManufacturer(),
                i.getLifeLimitHours(), i.getLifeLimitCycles(),
                i.getAssemblyName(), i.getPosition());
    }
}
