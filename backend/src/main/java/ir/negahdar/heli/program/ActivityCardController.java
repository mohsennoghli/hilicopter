package ir.negahdar.heli.program;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/activity-cards")
public class ActivityCardController {

    private final ProgramService programService;

    public ActivityCardController(ProgramService programService) {
        this.programService = programService;
    }

    @GetMapping
    public List<ActivityCardDto> list(@RequestParam(required = false) String ataChapter) {
        return programService.listActivityCards(ataChapter);
    }
}
