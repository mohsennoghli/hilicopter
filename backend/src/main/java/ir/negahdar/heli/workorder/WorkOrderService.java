package ir.negahdar.heli.workorder;

import java.util.List;

/** Work-order (2408) operations: list, create, read, and lifecycle transitions. */
public interface WorkOrderService {

    List<WorkOrderDto> list(Long assetId, WorkOrderStatus status);

    WorkOrderDto getById(Long id);

    /** Full detail: header, task lines, parts, linked faults and test records. */
    WorkOrderDetailDto getDetail(Long id);

    WorkOrderDto create(WorkOrderRequest request);

    /**
     * Phase D (CH-24): create a DRAFT work order from a fault, with a
     * server-generated WO-XXXX number. The caller (DefectService) links
     * the fault to the order and moves the fault to IN_PROGRESS.
     */
    WorkOrderDto createForDefect(ir.negahdar.heli.defect.Defect defect);

    /**
     * Phase D (CH-24): "send to shop" — record the shop (free text, phase 1
     * has no separate shop entity) and move a DRAFT order to OPEN.
     */
    WorkOrderDto sendToShop(Long id, SendToShopRequest request);

    WorkOrderDto updateStatus(Long id, WorkOrderStatusRequest request);

    WorkOrder findById(Long id);
}
