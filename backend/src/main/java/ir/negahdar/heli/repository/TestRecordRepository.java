package ir.negahdar.heli.repository;

import ir.negahdar.heli.model.TestRecord;
import ir.negahdar.heli.model.TestResult;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TestRecordRepository extends JpaRepository<TestRecord, Long> {

    List<TestRecord> findByWorkOrderId(Long workOrderId);
    List<TestRecord> findByDefectId(Long defectId);
    boolean existsByWorkOrderIdAndResult(Long workOrderId, TestResult result);
}
