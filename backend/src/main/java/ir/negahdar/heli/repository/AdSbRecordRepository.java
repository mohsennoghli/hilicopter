package ir.negahdar.heli.repository;

import ir.negahdar.heli.model.AdSbRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AdSbRecordRepository extends JpaRepository<AdSbRecord, Long> {

    List<AdSbRecord> findByHelicopterId(Long helicopterId);
    List<AdSbRecord> findByPartId(Long partId);
}
