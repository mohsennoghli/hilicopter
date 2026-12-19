package ir.negahdar.heli.service.reference.impl;

import ir.negahdar.heli.exception.common.InvalidStateException;
import ir.negahdar.heli.exception.common.ResourceNotFoundException;
import ir.negahdar.heli.model.reference.AircraftType;
import ir.negahdar.heli.model.reference.AircraftTypeDto;
import ir.negahdar.heli.model.reference.AircraftTypeRequest;
import ir.negahdar.heli.repository.component.PartCatalogItemRepository;
import ir.negahdar.heli.repository.reference.AircraftTypeRepository;
import ir.negahdar.heli.service.reference.AircraftTypeService;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AircraftTypeServiceImpl implements AircraftTypeService {

    private final AircraftTypeRepository aircraftTypeRepository;
    private final PartCatalogItemRepository partCatalogItemRepository;

    public AircraftTypeServiceImpl(AircraftTypeRepository aircraftTypeRepository,
                                   PartCatalogItemRepository partCatalogItemRepository) {
        this.aircraftTypeRepository = aircraftTypeRepository;
        this.partCatalogItemRepository = partCatalogItemRepository;
    }

    @Override
    public List<AircraftTypeDto> listAircraftTypes() {
        return aircraftTypeRepository.findAllByOrderByCodeAsc().stream()
                .map(this::toDto).toList();
    }

    @Override
    @Transactional
    public AircraftTypeDto createAircraftType(AircraftTypeRequest request) {
        checkUnique(null, request);
        AircraftType type = new AircraftType();
        apply(type, request);
        return toDto(aircraftTypeRepository.save(type));
    }

    @Override
    @Transactional
    public AircraftTypeDto updateAircraftType(Long id, AircraftTypeRequest request) {
        AircraftType type = find(id);
        checkUnique(id, request);
        if (!type.getCode().equals(request.code())
                && partCatalogItemRepository.existsByAircraftTypeCode(type.getCode())) {
            throw new InvalidStateException(
                    "Modreska code cannot change while the type has parts in the bank: "
                            + type.getCode());
        }
        apply(type, request);
        return toDto(aircraftTypeRepository.save(type));
    }

    @Override
    @Transactional
    public void deleteAircraftType(Long id) {
        AircraftType type = find(id);
        if (partCatalogItemRepository.existsByAircraftTypeCode(type.getCode())) {
            throw new InvalidStateException(
                    "Aircraft type has parts in the bank and cannot be deleted: "
                            + type.getName());
        }
        aircraftTypeRepository.delete(type);
    }

    private AircraftType find(Long id) {
        return aircraftTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Aircraft type not found: " + id));
    }

    private void checkUnique(Long selfId, AircraftTypeRequest request) {
        aircraftTypeRepository.findByCode(request.code())
                .filter(t -> !t.getId().equals(selfId))
                .ifPresent(t -> {
                    throw new InvalidStateException(
                            "Modreska code already exists: " + request.code());
                });
        aircraftTypeRepository.findByName(request.name())
                .filter(t -> !t.getId().equals(selfId))
                .ifPresent(t -> {
                    throw new InvalidStateException(
                            "Aircraft type name already exists: " + request.name());
                });
    }

    private void apply(AircraftType type, AircraftTypeRequest request) {
        type.setCode(request.code().trim());
        type.setName(request.name().trim());
        type.setManufacturer(blankToNull(request.manufacturer()));
        type.setRole(blankToNull(request.role()));
        type.setEngineCount(request.engineCount());
        type.setDescription(blankToNull(request.description()));
    }

    private String blankToNull(String v) {
        return v == null || v.isBlank() ? null : v.trim();
    }

    private AircraftTypeDto toDto(AircraftType t) {
        return new AircraftTypeDto(t.getId(), t.getCode(), t.getName(),
                t.getManufacturer(), t.getRole(), t.getEngineCount(),
                t.getDescription());
    }
}
