package ir.negahdar.heli.repository;

import ir.negahdar.heli.model.Defect;
import ir.negahdar.heli.model.DefectStatus;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DefectRepository extends JpaRepository<Defect, Long> {

    List<Defect> findByAssetId(Long assetId);
    List<Defect> findByAssetIdAndStatus(Long assetId, DefectStatus status);
    List<Defect> findByStatus(DefectStatus status);
    List<Defect> findByWorkOrderId(Long workOrderId);
    /** All defects reported on one Form -13 record, in report order. */
    List<Defect> findByForm13IdOrderByIdAsc(Long form13Id);
    long countByAssetIdAndStatus(Long assetId, DefectStatus status);
    /** CH-28: repetitions of the same fault — same asset, same title (failure mode), same ATA chapter. */
    long countByAssetIdAndTitleAndAtaChapter(Long assetId, String title, String ataChapter);
}
