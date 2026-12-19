package ir.negahdar.heli.service.program.impl;

import ir.negahdar.heli.exception.common.InvalidStateException;
import ir.negahdar.heli.exception.common.ResourceNotFoundException;
import ir.negahdar.heli.model.program.ActivityCard;
import ir.negahdar.heli.model.program.ActivityCardDto;
import ir.negahdar.heli.model.program.ActivityCardRequest;
import ir.negahdar.heli.model.directive.ComplianceStatus;
import ir.negahdar.heli.model.program.Inspection;
import ir.negahdar.heli.model.program.InspectionCompleteRequest;
import ir.negahdar.heli.model.program.InspectionDto;
import ir.negahdar.heli.model.program.InspectionDueCalculator;
import ir.negahdar.heli.model.program.InspectionItem;
import ir.negahdar.heli.model.program.InspectionRequest;
import ir.negahdar.heli.model.program.InspectionStatus;
import ir.negahdar.heli.model.program.InspectionUpdateRequest;
import ir.negahdar.heli.model.directive.Modification;
import ir.negahdar.heli.model.directive.ModificationDto;
import ir.negahdar.heli.model.program.Program;
import ir.negahdar.heli.model.program.ProgramDto;
import ir.negahdar.heli.model.program.ProgramRequest;
import ir.negahdar.heli.model.program.ProgramStatus;
import ir.negahdar.heli.model.program.ProgramStatusRequest;
import ir.negahdar.heli.model.reference.Reference;
import ir.negahdar.heli.model.program.VisitType;
import ir.negahdar.heli.repository.program.ActivityCardRepository;
import ir.negahdar.heli.repository.program.InspectionItemRepository;
import ir.negahdar.heli.repository.program.InspectionRepository;
import ir.negahdar.heli.repository.directive.ModificationRepository;
import ir.negahdar.heli.repository.program.ProgramRepository;
import ir.negahdar.heli.repository.reference.ReferenceRepository;
import ir.negahdar.heli.service.program.ProgramService;
import ir.negahdar.heli.model.asset.Asset;
import ir.negahdar.heli.model.asset.Engine;
import ir.negahdar.heli.service.asset.AssetService;
import ir.negahdar.heli.service.reference.AircraftTypeService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ProgramServiceImpl implements ProgramService {

    private final ProgramRepository programRepository;
    private final ActivityCardRepository activityCardRepository;
    private final InspectionRepository inspectionRepository;
    private final InspectionItemRepository inspectionItemRepository;
    private final ReferenceRepository referenceRepository;
    private final ModificationRepository modificationRepository;
    private final AssetService assetService;
    // Activity cards belong to a type from the central registry, and
    // the twin-engine rule reads the registry engine count.
    private final AircraftTypeService aircraftTypeService;

    public ProgramServiceImpl(ProgramRepository programRepository,
                              ActivityCardRepository activityCardRepository,
                              InspectionRepository inspectionRepository,
                              InspectionItemRepository inspectionItemRepository,
                              ReferenceRepository referenceRepository,
                              ModificationRepository modificationRepository,
                              AssetService assetService,
                              AircraftTypeService aircraftTypeService) {
        this.programRepository = programRepository;
        this.activityCardRepository = activityCardRepository;
        this.inspectionRepository = inspectionRepository;
        this.inspectionItemRepository = inspectionItemRepository;
        this.referenceRepository = referenceRepository;
        this.modificationRepository = modificationRepository;
        this.assetService = assetService;
        this.aircraftTypeService = aircraftTypeService;
    }

    @Override
    public List<ProgramDto> listByAsset(Long assetId) {
        if (assetId != null) {
            assetService.findById(assetId);
            return programRepository.findByAssetId(assetId).stream().map(this::toDto).toList();
        }
        return programRepository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    @Transactional
    public ProgramDto createProgram(ProgramRequest request) {
        Asset asset = assetService.findById(request.assetId());
        ActivityCard card = activityCardRepository.findById(request.activityCardId())
                .orElseThrow(() -> new ResourceNotFoundException("Activity card not found: " + request.activityCardId()));
        if (programRepository.findByAssetIdAndActivityCardId(asset.getId(), card.getId()).isPresent()) {
            throw new InvalidStateException("A program from this activity card already exists for this aircraft.");
        }
        Program program = new Program();
        program.setAsset(asset);
        program.setActivityCard(card);
        program.setTitle(request.title() == null || request.title().isBlank() ? card.getTitle() : request.title());
        program.setIntervalHours(request.intervalHours());
        program.setIntervalCycles(request.intervalCycles());
        program.setIntervalDays(request.intervalDays());
        program.setLastDoneHours(request.lastDoneHours());
        program.setLastDoneDate(request.lastDoneDate());
        program.setNextDueHours(request.nextDueHours());
        program.setNextDueDate(request.nextDueDate());
        program.setStatus(ProgramStatus.ACTIVE);
        program.setCreatedAt(LocalDateTime.now());
        return toDto(programRepository.save(program));
    }

    @Override
    @Transactional
    public ProgramDto updateProgramStatus(Long id, ProgramStatusRequest request) {
        Program program = programRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Program not found: " + id));
        program.setStatus(parseStatus(request == null ? null : request.status()));
        return toDto(programRepository.save(program));
    }

    private ProgramStatus parseStatus(String value) {
        if (value == null || value.isBlank()) {
            throw new InvalidStateException("Program status is required.");
        }
        try {
            return ProgramStatus.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidStateException("Invalid program status: " + value);
        }
    }

    @Override
    public List<ActivityCardDto> listActivityCards(String ataChapter) {
        List<ActivityCard> cards = ataChapter == null
                ? activityCardRepository.findAll()
                : activityCardRepository.findByAtaChapter(ataChapter);
        return cards.stream().map(this::toActivityCardDto).toList();
    }

    @Override
    @Transactional
    public ActivityCardDto createActivityCard(ActivityCardRequest request) {
        if (activityCardRepository.findByTaskNumber(request.taskNumber()).isPresent()) {
            throw new InvalidStateException("Activity card task number already exists: " + request.taskNumber());
        }
        ActivityCard card = new ActivityCard();
        applyActivityCard(card, request);
        card.setCreatedDate(request.createdDate() == null ? LocalDate.now() : request.createdDate());
        return toActivityCardDto(activityCardRepository.save(card));
    }

    @Override
    @Transactional
    public ActivityCardDto updateActivityCard(Long id, ActivityCardRequest request) {
        ActivityCard card = activityCardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Activity card not found: " + id));
        if (!card.getTaskNumber().equals(request.taskNumber())
                && activityCardRepository.findByTaskNumber(request.taskNumber()).isPresent()) {
            throw new InvalidStateException("Activity card task number already exists: " + request.taskNumber());
        }
        applyActivityCard(card, request);
        return toActivityCardDto(activityCardRepository.save(card));
    }

    private void applyActivityCard(ActivityCard card, ActivityCardRequest request) {
        card.setTaskNumber(request.taskNumber());
        card.setAtaChapter(request.ataChapter());
        card.setTitle(request.title());
        card.setDescription(request.description());
        card.setReference(request.reference());
        card.setEstManHours(request.estManHours());
        card.setSource(request.source());
        // Central registry: a card belongs to a type defined in the
        // aircraft types form; an undefined type is rejected.
        card.setAircraftType(
                aircraftTypeService.requireRegisteredTypeName(request.aircraftType()));
    }

    @Override
    public List<InspectionDto> listInspections(Long assetId) {
        if (assetId != null) {
            assetService.findById(assetId);
            return inspectionRepository.findByAssetId(assetId).stream().map(this::toInspectionDto).toList();
        }
        return inspectionRepository.findAll().stream().map(this::toInspectionDto).toList();
    }

    @Override
    @Transactional
    public InspectionDto createInspection(InspectionRequest request) {
        Asset asset = assetService.findById(request.assetId());
        InspectionItem item = request.itemInspectionId() == null ? null
                : inspectionItemRepository.findById(request.itemInspectionId())
                .orElseThrow(() -> new ResourceNotFoundException("Inspection item not found: " + request.itemInspectionId()));
        Reference reference = resolveReference(request.referenceCode());
        if (reference == null && item != null) {
            reference = item.getReference();
        }
        String title = blankToNull(request.title());
        if (title == null && item != null) {
            title = item.getDescription();
        }
        if (title == null) {
            throw new InvalidStateException("Inspection title is required when no inspection item is given.");
        }
        String description = blankToNull(request.description());
        if (description == null && item != null) {
            description = item.getDescription();
        }
        Inspection inspection = new Inspection();
        inspection.setAsset(asset);
        inspection.setInspectionItem(item);
        inspection.setTitle(title);
        inspection.setDescription(description);
        inspection.setReference(reference);
        inspection.setIntervalHours(request.intervalHours() == null && item != null
                ? item.getFrequencyHours() : request.intervalHours());
        inspection.setIntervalDays(request.intervalDays() == null && item != null
                ? item.getFrequencyDays() : request.intervalDays());
        inspection.setFrequencyWeek(request.frequencyWeek() == null && item != null
                ? item.getFrequencyWeek() : request.frequencyWeek());
        inspection.setFrequencyMonth(request.frequencyMonth() == null && item != null
                ? item.getFrequencyMonth() : request.frequencyMonth());
        inspection.setFrequencyYear(request.frequencyYear() == null && item != null
                ? item.getFrequencyYear() : request.frequencyYear());
        inspection.setLastDoneDate(request.lastDoneDate());
        inspection.setNextDueDate(request.nextDueDate());
        inspection.setNextDueHours(request.nextDueHours());
        inspection.setNextDueLanding(request.nextDueLanding());
        inspection.setEngineSerial(requireEngineSerialForTwin(asset, blankToNull(request.engineSerial())));
        inspection.setVisitType(parseVisitType(request.visitType()));
        inspection.setPmpIntervalHours(request.pmpIntervalHours());
        inspection.setStatus(parseInspectionStatus(request.status()));
        inspection.setCreatedAt(LocalDateTime.now());
        return toInspectionDto(inspectionRepository.save(inspection));
    }

    @Override
    @Transactional
    public InspectionDto updateInspection(Long id, InspectionUpdateRequest request) {
        Inspection inspection = inspectionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inspection not found: " + id));
        // Only reference, frequency and last-time / next-due fields are
        // editable; asset, item, title, description and status are not
        // part of the request and therefore never change here.
        boolean dueChanged = !Objects.equals(inspection.getNextDueDate(), request.nextDueDate())
                || !Objects.equals(inspection.getNextDueHours(), request.nextDueHours())
                || !Objects.equals(inspection.getNextDueLanding(), request.nextDueLanding());
        if (dueChanged && dueHasPassed(inspection)) {
            if (request.dueChangeAuthorization() == null || request.dueChangeAuthorization().isBlank()) {
                throw new InvalidStateException("Changing the due time of an inspection whose due has passed requires an authorization reference.");
            }
            inspection.setDueChangeAuthorization(request.dueChangeAuthorization().trim());
            inspection.setDueChangeDate(LocalDate.now());
            inspection.setDueChangedBy(blankToNull(request.dueChangedBy()));
        }
        inspection.setReference(resolveReference(request.referenceCode()));
        inspection.setIntervalHours(request.intervalHours());
        inspection.setIntervalDays(request.intervalDays());
        inspection.setFrequencyWeek(request.frequencyWeek());
        inspection.setFrequencyMonth(request.frequencyMonth());
        inspection.setFrequencyYear(request.frequencyYear());
        inspection.setLastDoneDate(request.lastDoneDate());
        inspection.setNextDueDate(request.nextDueDate());
        inspection.setNextDueHours(request.nextDueHours());
        inspection.setNextDueLanding(request.nextDueLanding());
        inspection.setEngineSerial(requireEngineSerialForTwin(inspection.getAsset(),
                blankToNull(request.engineSerial())));
        inspection.setVisitType(parseVisitType(request.visitType()));
        inspection.setPmpIntervalHours(request.pmpIntervalHours());
        return toInspectionDto(inspectionRepository.save(inspection));
    }

    @Override
    @Transactional
    public InspectionDto completeInspection(Long id, InspectionCompleteRequest request) {
        Inspection inspection = inspectionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inspection not found: " + id));
        if (inspection.getStatus() == InspectionStatus.TRANSFERRED) {
            throw new InvalidStateException("A transferred inspection cannot be completed: " + id
                    + " — it lives on form -13 now.");
        }
        if (inspection.getStatus() == InspectionStatus.CANCELLED) {
            throw new InvalidStateException("A cancelled inspection cannot be completed: " + id);
        }
        BigDecimal actualHours = request == null || request.actualHours() == null
                ? inspection.getAsset().getTotalHours() : request.actualHours();
        LocalDate actualDate = request == null || request.actualDate() == null
                ? LocalDate.now() : request.actualDate();
        inspection.setLastDoneHours(actualHours);
        inspection.setLastDoneDate(actualDate);
        VisitType visitType = inspection.getVisitType() == null ? VisitType.OTHER : inspection.getVisitType();
        inspection.setNextDueHours(InspectionDueCalculator.nextDueHours(
                visitType, inspection.getNextDueHours(), actualHours, inspection.getIntervalHours()));
        inspection.setNextDueDate(InspectionDueCalculator.nextDueDate(
                visitType, inspection.getNextDueDate(), actualDate, inspection.getIntervalDays()));
        // A recurring item goes back into the cycle; a one-off item (no
        // interval at all) is done for good.
        inspection.setStatus(inspection.getIntervalHours() == null && inspection.getIntervalDays() == null
                ? InspectionStatus.COMPLETED : InspectionStatus.ACTIVE);
        return toInspectionDto(inspectionRepository.save(inspection));
    }

    /**
     * CC-02: an inspection for a twin-engine aircraft must name the engine
     * it belongs to (doc controls 3–5 of §4-3-4). For a single-engine
     * aircraft the serial stays optional free text.
     */
    private String requireEngineSerialForTwin(Asset asset, String engineSerial) {
        if (asset != null && aircraftTypeService.isTwinEngineType(asset.getType())
                && engineSerial == null) {
            throw new InvalidStateException(
                    "Engine serial is required for a twin-engine aircraft — pick Engine 1 or Engine 2.");
        }
        return engineSerial;
    }

    /** Blank visit type reads as OTHER (the modal default). */
    private VisitType parseVisitType(String value) {
        if (value == null || value.isBlank()) {
            return VisitType.OTHER;
        }
        try {
            return VisitType.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidStateException("Invalid visit type: " + value);
        }
    }

    @Override
    @Transactional
    public void deleteInspection(Long id) {
        Inspection inspection = inspectionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inspection not found: " + id));
        inspectionRepository.delete(inspection);
    }

    /** Due has passed when the status is DUE/OVERDUE or the due date is past. */
    private boolean dueHasPassed(Inspection inspection) {
        if (inspection.getStatus() == InspectionStatus.DUE
                || inspection.getStatus() == InspectionStatus.OVERDUE) {
            return true;
        }
        return inspection.getNextDueDate() != null
                && inspection.getNextDueDate().isBefore(LocalDate.now());
    }

    private InspectionStatus parseInspectionStatus(String value) {
        if (value == null || value.isBlank()) {
            return InspectionStatus.ACTIVE;
        }
        try {
            return InspectionStatus.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidStateException("Invalid inspection status: " + value);
        }
    }

    private Reference resolveReference(String referenceCode) {
        if (referenceCode == null || referenceCode.isBlank()) {
            return null;
        }
        return referenceRepository.findByReferenceCode(referenceCode.trim())
                .orElseThrow(() -> new ResourceNotFoundException("Reference not found: " + referenceCode.trim()));
    }

    private String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }

    @Override
    public List<ModificationDto> listModifications(Long assetId) {
        if (assetId != null) {
            assetService.findById(assetId);
            return modificationRepository.findByAssetId(assetId).stream().map(this::toModificationDto).toList();
        }
        return modificationRepository.findAll().stream().map(this::toModificationDto).toList();
    }

    @Override
    @Transactional
    public InspectionDto createInspectionForDirective(Long assetId, String title,
                                                      String description, LocalDate nextDueDate) {
        assetService.findById(assetId);
        for (Inspection existing : inspectionRepository.findByAssetId(assetId)) {
            if (existing.getTitle() != null && existing.getTitle().equalsIgnoreCase(title)) {
                return toInspectionDto(existing);
            }
        }
        Inspection inspection = new Inspection();
        inspection.setAsset(assetService.findById(assetId));
        inspection.setTitle(title);
        inspection.setDescription(description);
        inspection.setNextDueDate(nextDueDate);
        inspection.setStatus(InspectionStatus.ACTIVE);
        inspection.setCreatedAt(LocalDateTime.now());
        return toInspectionDto(inspectionRepository.save(inspection));
    }

    @Override
    @Transactional
    public ModificationDto createModificationForDirective(Long assetId, String modificationNumber,
                                                          String title, String mwoReference) {
        assetService.findById(assetId);
        for (Modification existing : modificationRepository.findByAssetId(assetId)) {
            if (existing.getModificationNumber() != null
                    && existing.getModificationNumber().equalsIgnoreCase(modificationNumber)) {
                return toModificationDto(existing);
            }
        }
        Modification modification = new Modification();
        modification.setAsset(assetService.findById(assetId));
        modification.setModificationNumber(modificationNumber);
        modification.setTitle(title);
        modification.setMwoReference(mwoReference);
        modification.setComplianceStatus(ComplianceStatus.PENDING);
        modification.setCreatedAt(LocalDateTime.now());
        return toModificationDto(modificationRepository.save(modification));
    }

    private InspectionDto toInspectionDto(Inspection i) {
        return new InspectionDto(i.getId(), i.getAsset().getId(), i.getTitle(),
                i.getDescription(), i.getIntervalHours(), i.getIntervalDays(),
                i.getLastDoneDate(), i.getNextDueDate(), i.getStatus(),
                i.getReference() == null ? null : i.getReference().getReferenceCode(),
                i.getReference() == null ? null : i.getReference().getId(),
                i.getFrequencyWeek(), i.getFrequencyMonth(), i.getFrequencyYear(),
                i.getNextDueHours(), i.getNextDueLanding(), i.getEngineSerial(),
                i.getInspectionItem() == null ? null : i.getInspectionItem().getId(),
                i.getDueChangeAuthorization(), i.getDueChangeDate(), i.getDueChangedBy(),
                i.getVisitType(), i.getPmpIntervalHours(), i.getLastDoneHours());
    }

    private ModificationDto toModificationDto(Modification m) {
        return new ModificationDto(m.getId(), m.getAsset().getId(), m.getModificationNumber(),
                m.getTitle(), m.getMwoReference(), m.getComplianceStatus(), m.getAppliedDate());
    }

    private ProgramDto toDto(Program p) {
        return new ProgramDto(p.getId(), p.getAsset().getId(), p.getActivityCard().getId(),
                p.getTitle(), p.getIntervalHours(), p.getIntervalCycles(), p.getIntervalDays(),
                p.getLastDoneHours(), p.getLastDoneDate(), p.getNextDueHours(), p.getNextDueDate(),
                p.getStatus(), p.getVisitType());
    }

    private ActivityCardDto toActivityCardDto(ActivityCard c) {
        return new ActivityCardDto(c.getId(), c.getTaskNumber(), c.getAtaChapter(),
                c.getTitle(), c.getDescription(), c.getReference(),
                c.getEstManHours(), c.getSource(), c.getCreatedDate(),
                c.getApplicableTypes(), c.getAircraftType(), c.getSourceRef());
    }
}
