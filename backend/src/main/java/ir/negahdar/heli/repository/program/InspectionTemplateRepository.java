package ir.negahdar.heli.repository.program;

import ir.negahdar.heli.model.program.InspectionTemplate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface InspectionTemplateRepository extends JpaRepository<InspectionTemplate, Long> {

    List<InspectionTemplate> findByHelicopterModel(String helicopterModel);

    Optional<InspectionTemplate> findByHelicopterModelAndInspectionItemId(String helicopterModel, Long inspectionItemId);

    /** How many templates use the reference with this code. */
    long countByReferenceReferenceCode(String referenceCode);

    /** Whether any template uses this inspection item. */
    boolean existsByInspectionItemId(Long inspectionItemId);

    boolean existsByHelicopterModel(String helicopterModel);

    /** Type rename in the central registry propagates to the templates of the type. */
    @Modifying
    @Query("UPDATE InspectionTemplate t SET t.helicopterModel = :newType "
            + "WHERE t.helicopterModel = :oldType")
    int renameHelicopterModel(@Param("oldType") String oldType, @Param("newType") String newType);
}
