package ir.negahdar.heli.repository.defect;

import ir.negahdar.heli.model.defect.RelatedAction;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RelatedActionRepository extends JpaRepository<RelatedAction, Long> {

    List<RelatedAction> findByDefectIdOrderByLineNoAsc(Long defectId);
}
