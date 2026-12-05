package ir.negahdar.heli.defect;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RelatedActionRepository extends JpaRepository<RelatedAction, Long> {

    List<RelatedAction> findByDefectIdOrderByLineNoAsc(Long defectId);
}
