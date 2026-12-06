package ir.negahdar.heli.unititem;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EngineRepository extends JpaRepository<Engine, Long> {

    List<Engine> findByAssetIdOrderByEngineNumberAsc(Long assetId);
}
