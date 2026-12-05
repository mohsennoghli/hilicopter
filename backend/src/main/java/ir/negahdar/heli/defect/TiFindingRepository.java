package ir.negahdar.heli.defect;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TiFindingRepository extends JpaRepository<TiFinding, Long> {

    List<TiFinding> findByDefectId(Long defectId);
}
