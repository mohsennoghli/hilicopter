package ir.negahdar.heli.workorder;

import java.util.List;

/** Work-order (2408) operations: list, create, read, and lifecycle transitions. */
public interface WorkOrderService {

    List<WorkOrderDto> list(Long helicopterId, WorkOrderStatus status);

    WorkOrderDto getById(Long id);

    WorkOrderDto create(WorkOrderRequest request);

    WorkOrderDto updateStatus(Long id, WorkOrderStatusRequest request);

    WorkOrder findById(Long id);
}
