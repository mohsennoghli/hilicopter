package ir.negahdar.heli.repository;

import ir.negahdar.heli.model.AdSbRecord;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdSbRecordRepository extends JpaRepository<AdSbRecord, Long> {

    List<AdSbRecord> findByAssetId(Long assetId);
    List<AdSbRecord> findByPartId(Long partId);
}
