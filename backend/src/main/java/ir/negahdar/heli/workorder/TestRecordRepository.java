package ir.negahdar.heli.workorder;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TestRecordRepository extends JpaRepository<TestRecord, Long> {

    List<TestRecord> findByWorkOrderId(Long workOrderId);
    List<TestRecord> findByDefectId(Long defectId);
    boolean existsByWorkOrderIdAndResult(Long workOrderId, TestResult result);
}
