package ir.negahdar.heli.program;

import ir.negahdar.heli.common.exception.InvalidStateException;
import ir.negahdar.heli.common.exception.ResourceNotFoundException;
import ir.negahdar.heli.unititem.Asset;
import ir.negahdar.heli.unititem.AssetService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProgramServiceImpl implements ProgramService {

    private final ProgramRepository programRepository;
    private final ActivityCardRepository activityCardRepository;
    private final InspectionRepository inspectionRepository;
    private final ModificationRepository modificationRepository;
    private final AssetService assetService;

    public ProgramServiceImpl(ProgramRepository programRepository,
                              ActivityCardRepository activityCardRepository,
                              InspectionRepository inspectionRepository,
                              ModificationRepository modificationRepository,
                              AssetService assetService) {
        this.programRepository = programRepository;
        this.activityCardRepository = activityCardRepository;
        this.inspectionRepository = inspectionRepository;
        this.modificationRepository = modificationRepository;
        this.assetService = assetService;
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
                i.getLastDoneDate(), i.getNextDueDate(), i.getStatus());
    }

    private ModificationDto toModificationDto(Modification m) {
        return new ModificationDto(m.getId(), m.getAsset().getId(), m.getModificationNumber(),
                m.getTitle(), m.getMwoReference(), m.getComplianceStatus(), m.getAppliedDate());
    }

    private ProgramDto toDto(Program p) {
        return new ProgramDto(p.getId(), p.getAsset().getId(), p.getActivityCard().getId(),
                p.getTitle(), p.getIntervalHours(), p.getIntervalCycles(), p.getIntervalDays(),
                p.getLastDoneHours(), p.getLastDoneDate(), p.getNextDueHours(), p.getNextDueDate(),
                p.getStatus());
    }

    private ActivityCardDto toActivityCardDto(ActivityCard c) {
        return new ActivityCardDto(c.getId(), c.getTaskNumber(), c.getAtaChapter(),
                c.getTitle(), c.getDescription(), c.getReference(),
                c.getEstManHours(), c.getSource(), c.getCreatedDate());
    }
}
