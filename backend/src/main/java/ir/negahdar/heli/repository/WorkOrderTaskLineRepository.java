package ir.negahdar.heli.repository;

import ir.negahdar.heli.model.WorkOrderTaskLine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface WorkOrderTaskLineRepository extends JpaRepository<WorkOrderTaskLine, Long> {

    List<WorkOrderTaskLine> findByWorkOrderIdOrderBySequenceAsc(Long workOrderId);
}
