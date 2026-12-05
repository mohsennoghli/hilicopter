package ir.negahdar.heli.workorder;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface WorkOrderRepository extends JpaRepository<WorkOrder, Long> {

    Optional<WorkOrder> findByWoNumber(String woNumber);
    List<WorkOrder> findByAssetId(Long assetId);
    List<WorkOrder> findByAssetIdAndStatus(Long assetId, WorkOrderStatus status);
}
