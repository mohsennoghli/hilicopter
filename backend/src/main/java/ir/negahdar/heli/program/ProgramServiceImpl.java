package ir.negahdar.heli.program;

import ir.negahdar.heli.unititem.HelicopterService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProgramServiceImpl implements ProgramService {

    private final ProgramRepository programRepository;
    private final ActivityCardRepository activityCardRepository;
    private final HelicopterService helicopterService;

    public ProgramServiceImpl(ProgramRepository programRepository,
                              ActivityCardRepository activityCardRepository,
                              HelicopterService helicopterService) {
        this.programRepository = programRepository;
        this.activityCardRepository = activityCardRepository;
        this.helicopterService = helicopterService;
    }

    @Override
    public List<ProgramDto> listByHelicopter(Long helicopterId) {
        if (helicopterId != null) {
            helicopterService.findById(helicopterId);
            return programRepository.findByHelicopterId(helicopterId).stream().map(this::toDto).toList();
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

    private ProgramDto toDto(Program p) {
        return new ProgramDto(p.getId(), p.getHelicopter().getId(), p.getActivityCard().getId(),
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
