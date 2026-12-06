package ir.negahdar.heli.repository;

import ir.negahdar.heli.model.CarryForward;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarryForwardRepository extends JpaRepository<CarryForward, Long> {

    List<CarryForward> findByAssetId(Long assetId);
    List<CarryForward> findByDefectId(Long defectId);
}
