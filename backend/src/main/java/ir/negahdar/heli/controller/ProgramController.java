package ir.negahdar.heli.controller;

import ir.negahdar.heli.dto.ProgramDto;
import ir.negahdar.heli.service.ProgramService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/programs")
public class ProgramController {

    private final ProgramService programService;

    public ProgramController(ProgramService programService) {
        this.programService = programService;
    }

    @GetMapping
    public List<ProgramDto> list(@RequestParam(required = false) Long helicopterId) {
        return programService.listByHelicopter(helicopterId);
    }
}
