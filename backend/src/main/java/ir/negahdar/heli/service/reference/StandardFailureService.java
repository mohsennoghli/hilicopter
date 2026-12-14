package ir.negahdar.heli.service.reference;

import ir.negahdar.heli.model.reference.StandardFailureDto;
import java.util.List;

/**
 * Standard failure modes: read-only. The rows come from investigation
 * reports (seeded in Flyway V16); there is no hand editing — an admin
 * corrects them from the source documents, not through the API.
 */
public interface StandardFailureService {

    List<StandardFailureDto> listStandardFailures();

    /** Failures applying to one helicopter type (exact match on the list). */
    List<StandardFailureDto> listStandardFailuresByType(String type);

    StandardFailureDto getStandardFailure(Long id);
}
