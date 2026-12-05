package ir.negahdar.heli.controller;

import ir.negahdar.heli.dto.ActivityCardDto;
import ir.negahdar.heli.repository.ActivityCardRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/activity-cards")
public class ActivityCardController {

    private final ActivityCardRepository activityCardRepository;

    public ActivityCardController(ActivityCardRepository activityCardRepository) {
        this.activityCardRepository = activityCardRepository;
    }

    @GetMapping
    public List<ActivityCardDto> list(@RequestParam(required = false) String ataChapter) {
        List<ir.negahdar.heli.model.ActivityCard> cards = ataChapter == null
                ? activityCardRepository.findAll()
                : activityCardRepository.findByAtaChapter(ataChapter);
        return cards.stream()
                .map(c -> new ActivityCardDto(c.getId(), c.getTaskNumber(), c.getAtaChapter(),
                        c.getTitle(), c.getDescription(), c.getReference(),
                        c.getEstManHours(), c.getSource(), c.getCreatedDate()))
                .toList();
    }
}
