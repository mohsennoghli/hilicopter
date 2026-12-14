package ir.negahdar.heli.service.workorder;

import ir.negahdar.heli.model.defect.Defect;
import ir.negahdar.heli.service.defect.DefectService;
import ir.negahdar.heli.model.program.Program;
import ir.negahdar.heli.model.workorder.SendToShopRequest;
import ir.negahdar.heli.model.workorder.WorkOrder;
import ir.negahdar.heli.model.workorder.WorkOrderDetailDto;
import ir.negahdar.heli.model.workorder.WorkOrderDto;
import ir.negahdar.heli.model.workorder.WorkOrderRequest;
import ir.negahdar.heli.model.workorder.WorkOrderStatus;
import ir.negahdar.heli.model.workorder.WorkOrderStatusRequest;
import ir.negahdar.heli.model.workorder.WorkOrderTaskLineDto;
import ir.negahdar.heli.model.workorder.WorkOrderTaskLineRequest;
import ir.negahdar.heli.model.workorder.WorkOrderTaskLineUpdateRequest;
import java.util.List;
import java.util.Optional;
import ir.negahdar.heli.service.program.impl.DueTransferServiceImpl;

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
     * Automatic work-order generation (Wave 3): create a DRAFT work
     * order from a due -16 program — SCHEDULED type, ROUTINE priority
     * (planned program work, not an AOG fault), SCHEDULED_PROGRAM
     * source, server-generated WO-XXXX number, linked to the program
     * through work_orders.program_id (V21) so the duplicate check can
     * find it. Get-or-create: when the program already has an OPEN
     * work order, that order is returned and nothing is created.
     *
     * OPEN means any non-terminal status: DRAFT, OPEN, IN_PROGRESS,
     * AWAITING_PARTS, PENDING_APPROVAL. COMPLETED, VERIFIED and
     * CANCELLED are terminal — a program whose only orders are terminal
     * may generate a fresh one. The caller guarantees the program is
     * due; the manual path checks due in generateForProgram, the
     * due-transfer engine checked it before calling here.
     */
    WorkOrderDto createForProgram(Program program);

    /**
     * Manual trigger of automatic work-order generation: the "Generate
     * Work Order" button on a program row. Refuses when the program is
     * not due yet, or is SUSPENDED / COMPLETED; otherwise delegates to
     * createForProgram, so an already-open order is returned instead of
     * duplicated. The due rule mirrors the due-transfer engine
     * (DueTransferServiceImpl.isDue): due date today or past, or due
     * hours reached against the aircraft's total hours.
     */
    WorkOrderDto generateForProgram(Long programId);

    /** The program's OPEN work order, if one exists (see createForProgram for the OPEN set). */
    Optional<WorkOrderDto> findOpenForProgram(Long programId);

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
