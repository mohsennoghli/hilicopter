package ir.negahdar.heli.unititem;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface HistoricalRecordRepository extends JpaRepository<HistoricalRecord, Long> {

    List<HistoricalRecord> findByAssetIdOrderByEventDateDesc(Long assetId);
    List<HistoricalRecord> findByPartIdOrderByEventDateDesc(Long partId);
}
