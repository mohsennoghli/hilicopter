package ir.negahdar.heli.program;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AdSbRecordRepository extends JpaRepository<AdSbRecord, Long> {

    List<AdSbRecord> findByAssetId(Long assetId);
    List<AdSbRecord> findByPartId(Long partId);
}
