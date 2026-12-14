package ir.negahdar.heli.repository.defect;

import ir.negahdar.heli.model.defect.TiFinding;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TiFindingRepository extends JpaRepository<TiFinding, Long> {

    List<TiFinding> findByDefectId(Long defectId);
}
