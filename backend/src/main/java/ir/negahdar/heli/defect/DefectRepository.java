package ir.negahdar.heli.defect;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DefectRepository extends JpaRepository<Defect, Long> {

    List<Defect> findByAssetId(Long assetId);
    List<Defect> findByAssetIdAndStatus(Long assetId, DefectStatus status);
    List<Defect> findByStatus(DefectStatus status);
    List<Defect> findByWorkOrderId(Long workOrderId);
    long countByAssetIdAndStatus(Long assetId, DefectStatus status);
}
