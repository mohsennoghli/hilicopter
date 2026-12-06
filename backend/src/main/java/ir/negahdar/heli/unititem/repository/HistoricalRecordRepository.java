package ir.negahdar.heli.unititem.repository;

import ir.negahdar.heli.unititem.model.HistoricalRecord;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HistoricalRecordRepository extends JpaRepository<HistoricalRecord, Long> {

    List<HistoricalRecord> findByAssetIdOrderByEventDateDesc(Long assetId);
    List<HistoricalRecord> findByPartIdOrderByEventDateDesc(Long partId);
}
