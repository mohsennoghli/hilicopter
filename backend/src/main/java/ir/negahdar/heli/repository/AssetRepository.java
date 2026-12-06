package ir.negahdar.heli.repository;

import ir.negahdar.heli.model.Asset;
import ir.negahdar.heli.model.AssetStatus;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssetRepository extends JpaRepository<Asset, Long> {

    Optional<Asset> findByCode(String code);
    Optional<Asset> findBySerialNumber(String serialNumber);
    List<Asset> findByTypeContainingIgnoreCase(String type);
    List<Asset> findByStatus(AssetStatus status);
}
