package ir.negahdar.heli.repository.flight;

import ir.negahdar.heli.model.flight.FlightRecord;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface FlightRecordRepository extends JpaRepository<FlightRecord, Long> {

    /** Flight records of one asset, newest first. */
    List<FlightRecord> findByAssetIdOrderByIdDesc(Long assetId);

    /** The last (most recently created) flight record of one asset. */
    Optional<FlightRecord> findTopByAssetIdOrderByIdDesc(Long assetId);

    /** Type rename in the central registry propagates to the model on flight records. */
    @Modifying
    @Query("UPDATE FlightRecord f SET f.model = :newType WHERE f.model = :oldType")
    int renameModel(@Param("oldType") String oldType, @Param("newType") String newType);
}
