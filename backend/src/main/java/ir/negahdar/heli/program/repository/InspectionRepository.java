package ir.negahdar.heli.program.repository;

import ir.negahdar.heli.program.model.Inspection;
import ir.negahdar.heli.program.model.InspectionStatus;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface InspectionRepository extends JpaRepository<Inspection, Long> {

    List<Inspection> findByAssetId(Long assetId);

    /** How many inspections use the reference with this code. */
    long countByReferenceReferenceCode(String referenceCode);

    /** Whether any inspection was created from this inspection item. */
    boolean existsByInspectionItemId(Long inspectionItemId);

    /** Whether this asset already has an inspection from this item (apply skip rule). */
    boolean existsByAssetIdAndInspectionItemId(Long assetId, Long inspectionItemId);

    long countByStatus(InspectionStatus status);

    List<Inspection> findByStatus(InspectionStatus status);

    /** The inspections behind the "due soon" count, earliest due first. */
    @Query("SELECT i FROM Inspection i WHERE i.status = 'ACTIVE'"
            + " AND i.nextDueDate IS NOT NULL AND i.nextDueDate BETWEEN :today AND :inTwoDays"
            + " ORDER BY i.nextDueDate")
    List<Inspection> findDueSoonActive(@Param("today") LocalDate today,
                                       @Param("inTwoDays") LocalDate inTwoDays);

    /**
     * Due Soon — Complete Early: ACTIVE inspections whose next due date
     * falls within 2 days (the same rule the detail page uses).
     */
    @Query("SELECT COUNT(i) FROM Inspection i WHERE i.status = 'ACTIVE'"
            + " AND i.nextDueDate IS NOT NULL AND i.nextDueDate BETWEEN :today AND :inTwoDays")
    long countDueSoonActive(@Param("today") LocalDate today, @Param("inTwoDays") LocalDate inTwoDays);
}
