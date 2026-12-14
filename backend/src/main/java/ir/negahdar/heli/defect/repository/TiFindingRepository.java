package ir.negahdar.heli.defect.repository;

import ir.negahdar.heli.defect.model.TiFinding;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TiFindingRepository extends JpaRepository<TiFinding, Long> {

    List<TiFinding> findByDefectId(Long defectId);
}
