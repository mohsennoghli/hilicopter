package ir.negahdar.heli.repository;

import ir.negahdar.heli.model.RelatedAction;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RelatedActionRepository extends JpaRepository<RelatedAction, Long> {

    List<RelatedAction> findByDefectIdOrderByLineNoAsc(Long defectId);
}
