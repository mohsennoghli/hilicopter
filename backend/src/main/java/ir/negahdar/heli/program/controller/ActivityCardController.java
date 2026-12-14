package ir.negahdar.heli.program.controller;

import ir.negahdar.heli.program.model.ActivityCardDto;
import ir.negahdar.heli.program.model.ActivityCardRequest;
import ir.negahdar.heli.program.service.ProgramService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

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

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ActivityCardDto create(@Valid @RequestBody ActivityCardRequest request) {
        return programService.createActivityCard(request);
    }

    @PutMapping("/{id}")
    public ActivityCardDto update(@PathVariable Long id,
                                  @Valid @RequestBody ActivityCardRequest request) {
        return programService.updateActivityCard(id, request);
    }
}
