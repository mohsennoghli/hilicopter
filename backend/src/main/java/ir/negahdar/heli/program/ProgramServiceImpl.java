package ir.negahdar.heli.program;

import ir.negahdar.heli.unititem.AssetService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
    public List<ActivityCardDto> listActivityCards(String ataChapter) {
        List<ActivityCard> cards = ataChapter == null
                ? activityCardRepository.findAll()
                : activityCardRepository.findByAtaChapter(ataChapter);
        return cards.stream().map(this::toActivityCardDto).toList();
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
