package ir.negahdar.heli.program;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/inspections")
public class InspectionController {

    private final ProgramService programService;

    public InspectionController(ProgramService programService) {
        this.programService = programService;
    }

    @GetMapping
    public List<InspectionDto> list(@RequestParam(required = false) Long assetId) {
        return programService.listInspections(assetId);
    }
}
