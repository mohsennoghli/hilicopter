package ir.negahdar.heli.repository;

import ir.negahdar.heli.model.CarryForward;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CarryForwardRepository extends JpaRepository<CarryForward, Long> {

    List<CarryForward> findByHelicopterId(Long helicopterId);
    List<CarryForward> findByDefectId(Long defectId);
}
