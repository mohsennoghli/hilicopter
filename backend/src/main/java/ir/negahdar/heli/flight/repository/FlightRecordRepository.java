package ir.negahdar.heli.flight.repository;

import ir.negahdar.heli.flight.model.FlightRecord;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FlightRecordRepository extends JpaRepository<FlightRecord, Long> {

    /** Flight records of one asset, newest first. */
    List<FlightRecord> findByAssetIdOrderByIdDesc(Long assetId);

    /** The last (most recently created) flight record of one asset. */
    Optional<FlightRecord> findTopByAssetIdOrderByIdDesc(Long assetId);
}
