package ir.negahdar.heli.repository.asset;

import ir.negahdar.heli.model.asset.HistoricalRecord;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HistoricalRecordRepository extends JpaRepository<HistoricalRecord, Long> {

    List<HistoricalRecord> findByAssetIdOrderByEventDateDesc(Long assetId);
    List<HistoricalRecord> findByPartIdOrderByEventDateDesc(Long partId);
}
