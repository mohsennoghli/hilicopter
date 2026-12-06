package ir.negahdar.heli.repository;

import ir.negahdar.heli.model.WorkOrder;
import ir.negahdar.heli.model.WorkOrderStatus;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkOrderRepository extends JpaRepository<WorkOrder, Long> {

    Optional<WorkOrder> findByWoNumber(String woNumber);
    List<WorkOrder> findByAssetId(Long assetId);
    List<WorkOrder> findByAssetIdAndStatus(Long assetId, WorkOrderStatus status);

    /** Work orders by status, for the Reports chart. */
    @Query("SELECT w.status, COUNT(w) FROM WorkOrder w GROUP BY w.status")
    List<Object[]> countByStatus();
}
