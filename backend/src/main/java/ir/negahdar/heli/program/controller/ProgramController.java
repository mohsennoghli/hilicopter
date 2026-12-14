package ir.negahdar.heli.program.controller;

import ir.negahdar.heli.program.model.ProgramDto;
import ir.negahdar.heli.program.model.ProgramRequest;
import ir.negahdar.heli.program.model.ProgramStatusRequest;
import ir.negahdar.heli.program.service.ProgramService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/programs")
public class ProgramController {

    private final ProgramService programService;

    public ProgramController(ProgramService programService) {
        this.programService = programService;
    }

    @GetMapping
    public List<ProgramDto> list(@RequestParam(required = false) Long assetId) {
        return programService.listByAsset(assetId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProgramDto create(@Valid @RequestBody ProgramRequest request) {
        return programService.createProgram(request);
    }

    @PatchMapping("/{id}/status")
    public ProgramDto updateStatus(@PathVariable Long id,
                                   @RequestBody ProgramStatusRequest request) {
        return programService.updateProgramStatus(id, request);
    }
}
