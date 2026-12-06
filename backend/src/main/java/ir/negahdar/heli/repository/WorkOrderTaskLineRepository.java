package ir.negahdar.heli.repository;

import ir.negahdar.heli.model.WorkOrderTaskLine;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkOrderTaskLineRepository extends JpaRepository<WorkOrderTaskLine, Long> {

    List<WorkOrderTaskLine> findByWorkOrderIdOrderBySequenceAsc(Long workOrderId);
}
