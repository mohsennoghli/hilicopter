package ir.negahdar.heli.controller.reference;

import ir.negahdar.heli.model.reference.ExplodedViewFigureDto;
import ir.negahdar.heli.service.reference.ExplodedViewFigureService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Exploded-view figure index: read-only list. No write endpoints — the
 * rows are the figure index of TM 55-1520-236-23P-1 (Flyway V16).
 */
@RestController
@RequestMapping("/api/exploded-view-figures")
public class ExplodedViewFigureController {

    private final ExplodedViewFigureService explodedViewFigureService;

    public ExplodedViewFigureController(ExplodedViewFigureService explodedViewFigureService) {
        this.explodedViewFigureService = explodedViewFigureService;
    }

    @GetMapping
    public List<ExplodedViewFigureDto> list(@RequestParam(required = false) String type) {
        if (type == null || type.isBlank()) {
            return explodedViewFigureService.listExplodedViewFigures();
        }
        return explodedViewFigureService.listExplodedViewFiguresByType(type);
    }

    @GetMapping("/{id}")
    public ExplodedViewFigureDto get(@PathVariable Long id) {
        return explodedViewFigureService.getExplodedViewFigure(id);
    }
}
