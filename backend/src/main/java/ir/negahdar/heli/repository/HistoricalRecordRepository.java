package ir.negahdar.heli.repository;

import ir.negahdar.heli.model.HistoricalRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface HistoricalRecordRepository extends JpaRepository<HistoricalRecord, Long> {

    List<HistoricalRecord> findByHelicopterIdOrderByEventDateDesc(Long helicopterId);
    List<HistoricalRecord> findByPartIdOrderByEventDateDesc(Long partId);
}
