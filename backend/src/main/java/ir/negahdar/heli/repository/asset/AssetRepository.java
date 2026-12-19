package ir.negahdar.heli.repository.asset;

import ir.negahdar.heli.model.asset.Asset;
import ir.negahdar.heli.model.asset.AssetStatus;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AssetRepository extends JpaRepository<Asset, Long> {

    Optional<Asset> findByCode(String code);
    Optional<Asset> findBySerialNumber(String serialNumber);
    List<Asset> findByTypeContainingIgnoreCase(String type);
    List<Asset> findByStatus(AssetStatus status);
    List<Asset> findByType(String type);

    boolean existsByType(String type);

    /** Type rename in the central registry propagates to every helicopter. */
    @Modifying
    @Query("UPDATE Asset a SET a.type = :newType WHERE a.type = :oldType")
    int renameType(@Param("oldType") String oldType, @Param("newType") String newType);

    /** Fleet by status, for the Reports donut. */
    @Query("SELECT a.status, COUNT(a) FROM Asset a GROUP BY a.status")
    List<Object[]> countByStatus();

    /** Fleet by helicopter type, most common first. */
    @Query("SELECT a.type, COUNT(a) FROM Asset a GROUP BY a.type ORDER BY COUNT(a) DESC")
    List<Object[]> countByType();
}
