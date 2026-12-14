package ir.negahdar.heli.asset.repository;

import ir.negahdar.heli.asset.model.HistoricalRecord;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HistoricalRecordRepository extends JpaRepository<HistoricalRecord, Long> {

    List<HistoricalRecord> findByAssetIdOrderByEventDateDesc(Long assetId);
    List<HistoricalRecord> findByPartIdOrderByEventDateDesc(Long partId);
}
