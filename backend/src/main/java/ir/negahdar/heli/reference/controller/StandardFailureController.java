package ir.negahdar.heli.reference.controller;

import ir.negahdar.heli.reference.model.StandardFailureDto;
import ir.negahdar.heli.reference.service.StandardFailureService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Standard failure modes: read-only list. No write endpoints — the rows
 * come from investigation reports (Flyway V16) and are not hand-edited.
 */
@RestController
@RequestMapping("/api/standard-failures")
public class StandardFailureController {

    private final StandardFailureService standardFailureService;

    public StandardFailureController(StandardFailureService standardFailureService) {
        this.standardFailureService = standardFailureService;
    }

    @GetMapping
    public List<StandardFailureDto> list(@RequestParam(required = false) String type) {
        if (type == null || type.isBlank()) {
            return standardFailureService.listStandardFailures();
        }
        return standardFailureService.listStandardFailuresByType(type);
    }

    @GetMapping("/{id}")
    public StandardFailureDto get(@PathVariable Long id) {
        return standardFailureService.getStandardFailure(id);
    }
}
