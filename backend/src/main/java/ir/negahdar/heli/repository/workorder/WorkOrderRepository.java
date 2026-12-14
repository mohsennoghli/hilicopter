package ir.negahdar.heli.repository.workorder;

import ir.negahdar.heli.model.workorder.WorkOrder;
import ir.negahdar.heli.model.workorder.WorkOrderStatus;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkOrderRepository extends JpaRepository<WorkOrder, Long> {

    Optional<WorkOrder> findByWoNumber(String woNumber);
    List<WorkOrder> findByAssetId(Long assetId);
    List<WorkOrder> findByStatus(WorkOrderStatus status);
    List<WorkOrder> findByStatusIn(java.util.Collection<WorkOrderStatus> statuses);
    List<WorkOrder> findByAssetIdAndStatus(Long assetId, WorkOrderStatus status);

    /**
     * Work orders generated from one -16 program in any of the given
     * statuses — the duplicate check of automatic work-order generation
     * (V21) reads the OPEN set through this query.
     */
    List<WorkOrder> findByProgramIdAndStatusIn(Long programId, java.util.Collection<WorkOrderStatus> statuses);

    /** Work orders by status, for the Reports chart. */
    @Query("SELECT w.status, COUNT(w) FROM WorkOrder w GROUP BY w.status")
    List<Object[]> countByStatus();
}
