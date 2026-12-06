package ir.negahdar.heli.defect.repository;

import ir.negahdar.heli.defect.model.RecurringDefect;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RecurringDefectRepository extends JpaRepository<RecurringDefect, Long> {

    List<RecurringDefect> findByRecurringTrue();
    List<RecurringDefect> findByAssetId(Long assetId);
    /** CH-28: the one recurring row per (asset, ATA chapter, failure mode). */
    Optional<RecurringDefect> findByAssetIdAndAtaChapterAndFailureMode(Long assetId, String ataChapter, String failureMode);
}
