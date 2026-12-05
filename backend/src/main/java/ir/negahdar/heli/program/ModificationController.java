package ir.negahdar.heli.program;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/modifications")
public class ModificationController {

    private final ProgramService programService;

    public ModificationController(ProgramService programService) {
        this.programService = programService;
    }

    @GetMapping
    public List<ModificationDto> list(@RequestParam(required = false) Long assetId) {
        return programService.listModifications(assetId);
    }
}
