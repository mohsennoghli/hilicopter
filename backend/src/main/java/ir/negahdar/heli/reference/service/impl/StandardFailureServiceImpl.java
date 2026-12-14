package ir.negahdar.heli.reference.service.impl;

import ir.negahdar.heli.common.exception.ResourceNotFoundException;
import ir.negahdar.heli.reference.model.StandardFailure;
import ir.negahdar.heli.reference.model.StandardFailureDto;
import ir.negahdar.heli.reference.repository.StandardFailureRepository;
import ir.negahdar.heli.reference.service.StandardFailureService;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class StandardFailureServiceImpl implements StandardFailureService {

    private final StandardFailureRepository standardFailureRepository;

    public StandardFailureServiceImpl(StandardFailureRepository standardFailureRepository) {
        this.standardFailureRepository = standardFailureRepository;
    }

    @Override
    public List<StandardFailureDto> listStandardFailures() {
        return standardFailureRepository.findAllByOrderByCodeAsc().stream()
                .map(this::toDto).toList();
    }

    @Override
    public List<StandardFailureDto> listStandardFailuresByType(String type) {
        String wanted = type == null ? "" : type.trim();
        return listStandardFailures().stream()
                .filter(d -> appliesTo(d.applicableTypes(), wanted))
                .toList();
    }

    @Override
    public StandardFailureDto getStandardFailure(Long id) {
        return toDto(standardFailureRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Standard failure not found: " + id)));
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

    private StandardFailureDto toDto(StandardFailure f) {
        return new StandardFailureDto(f.getId(), f.getCode(), f.getTitle(),
                f.getSystemArea(), f.getAtaChapter(), f.getApplicableTypes(),
                f.getBasis(), f.getDescription(), f.getSourceKind(),
                f.getSourceName(), f.getSourceUrl(), f.isStatisticalRate());
    }
}
