package ir.negahdar.heli.asset.repository;

import ir.negahdar.heli.asset.model.Engine;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EngineRepository extends JpaRepository<Engine, Long> {

    List<Engine> findByAssetIdOrderByEngineNumberAsc(Long assetId);
}
