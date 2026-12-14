package ir.negahdar.heli.program.repository;

import ir.negahdar.heli.program.model.InspectionTemplate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InspectionTemplateRepository extends JpaRepository<InspectionTemplate, Long> {

    List<InspectionTemplate> findByHelicopterModel(String helicopterModel);

    Optional<InspectionTemplate> findByHelicopterModelAndInspectionItemId(String helicopterModel, Long inspectionItemId);

    /** How many templates use the reference with this code. */
    long countByReferenceReferenceCode(String referenceCode);

    /** Whether any template uses this inspection item. */
    boolean existsByInspectionItemId(Long inspectionItemId);
}
