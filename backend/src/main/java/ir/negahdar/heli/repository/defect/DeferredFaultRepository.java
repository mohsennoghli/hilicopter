package ir.negahdar.heli.repository.defect;

import ir.negahdar.heli.model.defect.DeferredFault;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeferredFaultRepository extends JpaRepository<DeferredFault, Long> {

    List<DeferredFault> findByDefectId(Long defectId);

    /** All -14-1 records whose fault belongs to one aircraft (print sheet CH-40). */
    List<DeferredFault> findByDefectAssetId(Long assetId);
}
