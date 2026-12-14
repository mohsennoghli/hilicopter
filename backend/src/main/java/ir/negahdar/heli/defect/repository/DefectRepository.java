package ir.negahdar.heli.defect.repository;

import ir.negahdar.heli.defect.model.Defect;
import ir.negahdar.heli.defect.model.StatusSymbol;
import ir.negahdar.heli.defect.model.DefectStatus;
import java.util.Collection;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface DefectRepository extends JpaRepository<Defect, Long> {

    List<Defect> findByAssetId(Long assetId);
    List<Defect> findByAssetIdAndStatus(Long assetId, DefectStatus status);
    List<Defect> findByStatus(DefectStatus status);
    List<Defect> findByStatusIn(Collection<DefectStatus> statuses);
    List<Defect> findByStatusSymbol(StatusSymbol statusSymbol);
    List<Defect> findByAtaChapter(String ataChapter);
    List<Defect> findByWorkOrderId(Long workOrderId);
    /** All defects reported on one Form -13 record, in report order. */
    List<Defect> findByForm13IdOrderByIdAsc(Long form13Id);
    long countByAssetIdAndStatus(Long assetId, DefectStatus status);
    /** CH-28: repetitions of the same fault — same asset, same title (failure mode), same ATA chapter. */
    long countByAssetIdAndTitleAndAtaChapter(Long assetId, String title, String ataChapter);

    /** Defects by status, for the Reports chart. */
    @Query("SELECT d.status, COUNT(d) FROM Defect d GROUP BY d.status")
    List<Object[]> countByStatus();

    /** Defects by status symbol (X / circled X / dash / diagonal). */
    @Query("SELECT d.statusSymbol, COUNT(d) FROM Defect d GROUP BY d.statusSymbol")
    List<Object[]> countBySymbol();

    /** Defects by ATA chapter, most common first (top 10 in the service). */
    @Query("SELECT d.ataChapter, COUNT(d) FROM Defect d GROUP BY d.ataChapter ORDER BY COUNT(d) DESC")
    List<Object[]> countByAtaChapter();
}
