package ir.negahdar.heli.reference.service;

import ir.negahdar.heli.reference.model.ExplodedViewFigureDto;
import java.util.List;

/**
 * Exploded-view figure index: read-only. The rows are the figure index
 * of TM 55-1520-236-23P-1 (seeded in Flyway V16); there is no hand
 * editing — an index is corrected from the source manual, not through
 * the API.
 */
public interface ExplodedViewFigureService {

    List<ExplodedViewFigureDto> listExplodedViewFigures();

    /** Figures applying to one helicopter type (exact match on the list). */
    List<ExplodedViewFigureDto> listExplodedViewFiguresByType(String type);

    ExplodedViewFigureDto getExplodedViewFigure(Long id);
}
