package ir.negahdar.heli.service;

import ir.negahdar.heli.model.Defect;
import ir.negahdar.heli.service.DefectService;
import ir.negahdar.heli.model.SendToShopRequest;
import ir.negahdar.heli.model.WorkOrder;
import ir.negahdar.heli.model.WorkOrderDetailDto;
import ir.negahdar.heli.model.WorkOrderDto;
import ir.negahdar.heli.model.WorkOrderRequest;
import ir.negahdar.heli.model.WorkOrderStatus;
import ir.negahdar.heli.model.WorkOrderStatusRequest;
import ir.negahdar.heli.model.WorkOrderTaskLineDto;
import ir.negahdar.heli.model.WorkOrderTaskLineRequest;
import ir.negahdar.heli.model.WorkOrderTaskLineUpdateRequest;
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
    WorkOrderDto createForDefect(Defect defect);

    /**
     * Phase D (CH-24): "send to shop" — record the shop (free text, phase 1
     * has no separate shop entity) and move a DRAFT order to OPEN.
     */
    WorkOrderDto sendToShop(Long id, SendToShopRequest request);

    WorkOrderDto updateStatus(Long id, WorkOrderStatusRequest request);

    /**
     * Add a task line to a work order. The order must not be in a terminal
     * state (COMPLETED, VERIFIED, CANCELLED); the referenced activity card,
     * when given, must exist.
     */
    WorkOrderTaskLineDto addTaskLine(Long id, WorkOrderTaskLineRequest request);

    /**
     * Partially update one task line of a work order. The order must not be
     * in a terminal state; the line must belong to the order.
     */
    WorkOrderTaskLineDto updateTaskLine(Long id, Long lineId, WorkOrderTaskLineUpdateRequest request);

    /** Delete one task line of a work order (not allowed in a terminal state). */
    void deleteTaskLine(Long id, Long lineId);

    WorkOrder findById(Long id);
}
