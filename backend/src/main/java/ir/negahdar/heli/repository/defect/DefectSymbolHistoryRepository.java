package ir.negahdar.heli.repository.defect;

import ir.negahdar.heli.model.defect.DefectSymbolHistory;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DefectSymbolHistoryRepository extends JpaRepository<DefectSymbolHistory, Long> {

    /** Symbol timeline of one defect, oldest event first. */
    List<DefectSymbolHistory> findByDefectIdOrderByCreatedAtAscIdAsc(Long defectId);
}
