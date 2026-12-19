package ir.negahdar.heli.service.reference.impl;

import ir.negahdar.heli.exception.common.InvalidStateException;
import ir.negahdar.heli.exception.common.ResourceNotFoundException;
import ir.negahdar.heli.model.asset.TwinEngineTypes;
import ir.negahdar.heli.model.component.PartCatalogItem;
import ir.negahdar.heli.model.program.ActivityCard;
import ir.negahdar.heli.model.reference.AircraftType;
import ir.negahdar.heli.model.reference.AircraftTypeDto;
import ir.negahdar.heli.model.reference.AircraftTypeRequest;
import ir.negahdar.heli.model.reference.ExplodedViewFigure;
import ir.negahdar.heli.model.reference.Reference;
import ir.negahdar.heli.model.reference.StandardFailure;
import ir.negahdar.heli.repository.asset.AssetRepository;
import ir.negahdar.heli.repository.component.PartCatalogItemRepository;
import ir.negahdar.heli.repository.flight.FlightRecordRepository;
import ir.negahdar.heli.repository.program.ActivityCardRepository;
import ir.negahdar.heli.repository.program.InspectionTemplateRepository;
import ir.negahdar.heli.repository.reference.AircraftTypeRepository;
import ir.negahdar.heli.repository.reference.ExplodedViewFigureRepository;
import ir.negahdar.heli.repository.reference.ReferenceRepository;
import ir.negahdar.heli.repository.reference.StandardFailureRepository;
import ir.negahdar.heli.service.reference.AircraftTypeService;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * The central aircraft-type registry. A type is defined here once,
 * with its unique 10-digit Modreska code and its parts bank; the
 * helicopter form, the activity cards and the inspection templates
 * only pick a type from here. Because those records store the type
 * name, a rename in this registry propagates to every record that
 * carries the name, and a Modreska code change carries the parts
 * bank with it — the registry stays the single definition.
 */
@Service
public class AircraftTypeServiceImpl implements AircraftTypeService {

    private final AircraftTypeRepository aircraftTypeRepository;
    private final PartCatalogItemRepository partCatalogItemRepository;
    // Records that carry the type name and must follow a rename (and
    // block a delete): helicopters, activity cards, inspection
    // templates and flight records store the name directly; activity
    // cards, standard failures, exploded-view figures and reference
    // documents also list it among comma-separated applicable types.
    private final AssetRepository assetRepository;
    private final ActivityCardRepository activityCardRepository;
    private final InspectionTemplateRepository inspectionTemplateRepository;
    private final FlightRecordRepository flightRecordRepository;
    private final StandardFailureRepository standardFailureRepository;
    private final ExplodedViewFigureRepository explodedViewFigureRepository;
    private final ReferenceRepository referenceRepository;

    public AircraftTypeServiceImpl(AircraftTypeRepository aircraftTypeRepository,
                                   PartCatalogItemRepository partCatalogItemRepository,
                                   AssetRepository assetRepository,
                                   ActivityCardRepository activityCardRepository,
                                   InspectionTemplateRepository inspectionTemplateRepository,
                                   FlightRecordRepository flightRecordRepository,
                                   StandardFailureRepository standardFailureRepository,
                                   ExplodedViewFigureRepository explodedViewFigureRepository,
                                   ReferenceRepository referenceRepository) {
        this.aircraftTypeRepository = aircraftTypeRepository;
        this.partCatalogItemRepository = partCatalogItemRepository;
        this.assetRepository = assetRepository;
        this.activityCardRepository = activityCardRepository;
        this.inspectionTemplateRepository = inspectionTemplateRepository;
        this.flightRecordRepository = flightRecordRepository;
        this.standardFailureRepository = standardFailureRepository;
        this.explodedViewFigureRepository = explodedViewFigureRepository;
        this.referenceRepository = referenceRepository;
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
        String oldCode = type.getCode();
        String oldName = type.getName();
        String newCode = request.code().trim();
        String newName = request.name().trim();

        // A Modreska code change (for example replacing a sample code
        // with the real one) must keep the parts bank. The bank rows
        // reference aircraft_types(code), so neither updating the type
        // first nor the bank first satisfies the foreign key, and a
        // portable ON UPDATE CASCADE migration would have to drop a
        // constraint whose generated name differs between H2 and
        // PostgreSQL. Instead, in this one transaction: snapshot the
        // bank rows, delete them, change the code, then re-insert the
        // same rows with the same ids under the new code (the id is
        // GENERATED BY DEFAULT AS IDENTITY on both databases, so an
        // explicit id is accepted). No part loses its id or data, and
        // any failure rolls the whole change back.
        List<BankPart> bank = List.of();
        if (!oldCode.equals(newCode)) {
            bank = snapshotBank(oldCode);
            partCatalogItemRepository.deleteAll(
                    partCatalogItemRepository
                            .findByAircraftTypeCodeOrderByPartNumberAsc(oldCode));
            partCatalogItemRepository.flush();
        }

        apply(type, request);
        aircraftTypeRepository.saveAndFlush(type);

        for (BankPart part : bank) {
            partCatalogItemRepository.insertWithId(part.id(), newCode,
                    part.partNumber(), part.nomenclature(), part.manufacturer(),
                    part.lifeLimitHours(), part.lifeLimitCycles(),
                    part.assemblyName(), part.position());
        }

        if (!oldName.equals(newName)) {
            propagateRename(oldName, newName);
        }
        return toDto(type);
    }

    @Override
    @Transactional
    public void deleteAircraftType(Long id) {
        AircraftType type = find(id);
        // A type that is in use anywhere cannot be deleted: the
        // records carrying its name (or its bank parts) would be
        // orphaned. Only a type nothing references can go.
        if (assetRepository.existsByType(type.getName())) {
            throw new InvalidStateException(
                    "Aircraft type has helicopters and cannot be deleted: "
                            + type.getName());
        }
        if (activityCardRepository.existsByAircraftType(type.getName())) {
            throw new InvalidStateException(
                    "Aircraft type has activity cards and cannot be deleted: "
                            + type.getName());
        }
        if (partCatalogItemRepository.existsByAircraftTypeCode(type.getCode())) {
            throw new InvalidStateException(
                    "Aircraft type has parts in the bank and cannot be deleted: "
                            + type.getName());
        }
        if (inspectionTemplateRepository.existsByHelicopterModel(type.getName())) {
            throw new InvalidStateException(
                    "Aircraft type has inspection templates and cannot be deleted: "
                            + type.getName());
        }
        aircraftTypeRepository.delete(type);
    }

    @Override
    public String requireRegisteredTypeName(String typeName) {
        String name = typeName == null ? "" : typeName.trim();
        return aircraftTypeRepository.findByName(name)
                .map(AircraftType::getName)
                .orElseThrow(() -> new InvalidStateException(
                        "Aircraft type is not defined in the aircraft types registry: "
                                + (name.isEmpty() ? "(blank)" : name)));
    }

    @Override
    public boolean isTwinEngineType(String typeName) {
        if (typeName == null || typeName.isBlank()) {
            return false;
        }
        return aircraftTypeRepository.findByName(typeName.trim())
                .map(AircraftType::getEngineCount)
                .map(engineCount -> engineCount >= 2)
                .orElseGet(() -> TwinEngineTypes.isTwinEngine(typeName));
    }

    /** One parts-bank row, copied out before its type changes code. */
    private record BankPart(Long id, String partNumber, String nomenclature,
            String manufacturer, BigDecimal lifeLimitHours,
            Integer lifeLimitCycles, String assemblyName, String position) {
    }

    private List<BankPart> snapshotBank(String typeCode) {
        return partCatalogItemRepository
                .findByAircraftTypeCodeOrderByPartNumberAsc(typeCode).stream()
                .map((PartCatalogItem p) -> new BankPart(p.getId(),
                        p.getPartNumber(), p.getNomenclature(), p.getManufacturer(),
                        p.getLifeLimitHours(), p.getLifeLimitCycles(),
                        p.getAssemblyName(), p.getPosition()))
                .toList();
    }

    /**
     * A rename follows the name everywhere it is stored: helicopters,
     * the owning type of activity cards, inspection-template models
     * and flight-record models directly, and the exact token in the
     * comma-separated applicable/covered type lists. Token matching is
     * whole-token, so renaming Mi-17 never touches a Mi-171 token.
     * The parts bank needs no rename step: it references the type by
     * Modreska code, and the type name shown for a bank part is read
     * back from this registry.
     */
    private void propagateRename(String oldName, String newName) {
        assetRepository.renameType(oldName, newName);
        activityCardRepository.renameAircraftType(oldName, newName);
        inspectionTemplateRepository.renameHelicopterModel(oldName, newName);
        flightRecordRepository.renameModel(oldName, newName);

        for (ActivityCard card : activityCardRepository
                .findByApplicableTypesContaining(oldName)) {
            String renamed = renameToken(card.getApplicableTypes(), oldName, newName);
            if (!renamed.equals(card.getApplicableTypes())) {
                card.setApplicableTypes(renamed);
                activityCardRepository.save(card);
            }
        }
        for (StandardFailure failure : standardFailureRepository
                .findByApplicableTypesContaining(oldName)) {
            String renamed = renameToken(failure.getApplicableTypes(), oldName, newName);
            if (!renamed.equals(failure.getApplicableTypes())) {
                failure.setApplicableTypes(renamed);
                standardFailureRepository.save(failure);
            }
        }
        for (ExplodedViewFigure figure : explodedViewFigureRepository
                .findByApplicableTypesContaining(oldName)) {
            String renamed = renameToken(figure.getApplicableTypes(), oldName, newName);
            if (!renamed.equals(figure.getApplicableTypes())) {
                figure.setApplicableTypes(renamed);
                explodedViewFigureRepository.save(figure);
            }
        }
        for (Reference reference : referenceRepository
                .findByCoveredTypesContaining(oldName)) {
            String renamed = renameToken(reference.getCoveredTypes(), oldName, newName);
            if (!renamed.equals(reference.getCoveredTypes())) {
                reference.setCoveredTypes(renamed);
                referenceRepository.save(reference);
            }
        }
    }

    /** Replace the whole comma-separated token oldName, never a substring. */
    private String renameToken(String typeList, String oldName, String newName) {
        if (typeList == null) {
            return null;
        }
        return Arrays.stream(typeList.split(",", -1))
                .map(token -> token.trim().equals(oldName) ? newName : token.trim())
                .collect(Collectors.joining(", "));
    }

    private AircraftType find(Long id) {
        return aircraftTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Aircraft type not found: " + id));
    }

    private void checkUnique(Long selfId, AircraftTypeRequest request) {
        aircraftTypeRepository.findByCode(request.code().trim())
                .filter(t -> !t.getId().equals(selfId))
                .ifPresent(t -> {
                    throw new InvalidStateException(
                            "Modreska code already exists: " + request.code().trim());
                });
        aircraftTypeRepository.findByName(request.name().trim())
                .filter(t -> !t.getId().equals(selfId))
                .ifPresent(t -> {
                    throw new InvalidStateException(
                            "Aircraft type name already exists: " + request.name().trim());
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
