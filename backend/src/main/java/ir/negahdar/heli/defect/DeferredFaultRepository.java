package ir.negahdar.heli.defect;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DeferredFaultRepository extends JpaRepository<DeferredFault, Long> {

    List<DeferredFault> findByDefectId(Long defectId);

    /** All -14-1 records whose fault belongs to one aircraft (print sheet CH-40). */
    List<DeferredFault> findByDefectAssetId(Long assetId);
}
