package ir.negahdar.heli.workorder;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface WorkOrderRepository extends JpaRepository<WorkOrder, Long> {

    Optional<WorkOrder> findByWoNumber(String woNumber);
    List<WorkOrder> findByHelicopterId(Long helicopterId);
    List<WorkOrder> findByHelicopterIdAndStatus(Long helicopterId, WorkOrderStatus status);
}
