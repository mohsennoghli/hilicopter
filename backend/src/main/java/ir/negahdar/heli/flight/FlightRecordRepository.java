package ir.negahdar.heli.flight;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface FlightRecordRepository extends JpaRepository<FlightRecord, Long> {

    /** Flight records of one asset, newest first. */
    List<FlightRecord> findByAssetIdOrderByIdDesc(Long assetId);

    /** The last (most recently created) flight record of one asset. */
    Optional<FlightRecord> findTopByAssetIdOrderByIdDesc(Long assetId);
}
