package ir.negahdar.heli.reference.service.impl;

import ir.negahdar.heli.common.exception.ResourceNotFoundException;
import ir.negahdar.heli.reference.model.ExplodedViewFigure;
import ir.negahdar.heli.reference.model.ExplodedViewFigureDto;
import ir.negahdar.heli.reference.repository.ExplodedViewFigureRepository;
import ir.negahdar.heli.reference.service.ExplodedViewFigureService;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ExplodedViewFigureServiceImpl implements ExplodedViewFigureService {

    private final ExplodedViewFigureRepository explodedViewFigureRepository;

    public ExplodedViewFigureServiceImpl(ExplodedViewFigureRepository explodedViewFigureRepository) {
        this.explodedViewFigureRepository = explodedViewFigureRepository;
    }

    @Override
    public List<ExplodedViewFigureDto> listExplodedViewFigures() {
        return explodedViewFigureRepository.findAllByOrderByIdAsc().stream()
                .map(this::toDto).toList();
    }

    @Override
    public List<ExplodedViewFigureDto> listExplodedViewFiguresByType(String type) {
        String wanted = type == null ? "" : type.trim();
        return listExplodedViewFigures().stream()
                .filter(d -> appliesTo(d.applicableTypes(), wanted))
                .toList();
    }

    @Override
    public ExplodedViewFigureDto getExplodedViewFigure(Long id) {
        return toDto(explodedViewFigureRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Exploded-view figure not found: " + id)));
    }

    /**
     * Exact match on the comma-separated applicable-types list (a LIKE
     * would false-positive: "Mi-17" must not match "Mi-171").
     */
    private boolean appliesTo(String applicableTypes, String wanted) {
        if (applicableTypes == null || wanted.isEmpty()) {
            return false;
        }
        return Arrays.stream(applicableTypes.split(","))
                .map(String::trim)
                .anyMatch(wanted::equals);
    }

    private ExplodedViewFigureDto toDto(ExplodedViewFigure f) {
        return new ExplodedViewFigureDto(f.getId(), f.getFigureNo(), f.getTitle(),
                f.getFunctionalGroup(), f.getManualPage(), f.getDocumentCode(),
                f.getSourceDoc(), f.getSourceType(), f.getApplicableTypes());
    }
}
