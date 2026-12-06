package ir.negahdar.heli.repository;

import ir.negahdar.heli.model.Engine;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EngineRepository extends JpaRepository<Engine, Long> {

    List<Engine> findByAssetIdOrderByEngineNumberAsc(Long assetId);
}
