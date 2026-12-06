package ir.negahdar.heli.program.repository;

import ir.negahdar.heli.program.model.Inspection;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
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
}
