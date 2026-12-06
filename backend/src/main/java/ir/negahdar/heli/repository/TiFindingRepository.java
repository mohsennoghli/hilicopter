package ir.negahdar.heli.repository;

import ir.negahdar.heli.model.TiFinding;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TiFindingRepository extends JpaRepository<TiFinding, Long> {

    List<TiFinding> findByDefectId(Long defectId);
}
