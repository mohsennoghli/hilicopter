package ir.negahdar.heli.repository.directive;

import ir.negahdar.heli.model.directive.AdSbRecord;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdSbRecordRepository extends JpaRepository<AdSbRecord, Long> {

    List<AdSbRecord> findByAssetId(Long assetId);
    List<AdSbRecord> findByPartId(Long partId);
}
