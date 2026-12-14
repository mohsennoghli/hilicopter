package ir.negahdar.heli.service.workorder.impl;

import ir.negahdar.heli.model.defect.StatusSymbol;
import ir.negahdar.heli.exception.common.InvalidStateException;
import ir.negahdar.heli.exception.common.ResourceNotFoundException;
import ir.negahdar.heli.service.component.impl.ComponentServiceImpl;
import ir.negahdar.heli.model.program.ActivityCard;
import ir.negahdar.heli.model.defect.Defect;
import ir.negahdar.heli.model.defect.DefectDto;
import ir.negahdar.heli.model.program.Program;
import ir.negahdar.heli.model.program.ProgramStatus;
import ir.negahdar.heli.repository.program.ActivityCardRepository;
import ir.negahdar.heli.repository.defect.DefectRepository;
import ir.negahdar.heli.repository.program.ProgramRepository;
import ir.negahdar.heli.service.asset.AssetService;
import ir.negahdar.heli.model.workorder.SendToShopRequest;
import ir.negahdar.heli.model.workorder.TaskLineStatus;
import ir.negahdar.heli.model.workorder.TestRecordDto;
import ir.negahdar.heli.model.workorder.TestResult;
import ir.negahdar.heli.model.workorder.WorkOrder;
import ir.negahdar.heli.model.workorder.WorkOrderDetailDto;
import ir.negahdar.heli.model.workorder.WorkOrderDto;
import ir.negahdar.heli.model.workorder.WorkOrderPartDto;
import ir.negahdar.heli.model.workorder.WorkOrderPriority;
import ir.negahdar.heli.model.workorder.WorkOrderRequest;
import ir.negahdar.heli.model.workorder.WorkOrderSource;
import ir.negahdar.heli.model.workorder.WorkOrderStatus;
import ir.negahdar.heli.model.workorder.WorkOrderStatusRequest;
import ir.negahdar.heli.model.workorder.WorkOrderTaskLine;
import ir.negahdar.heli.model.workorder.WorkOrderTaskLineDto;
import ir.negahdar.heli.model.workorder.WorkOrderTaskLineRequest;
import ir.negahdar.heli.model.workorder.WorkOrderTaskLineUpdateRequest;
import ir.negahdar.heli.model.workorder.WorkOrderType;
import ir.negahdar.heli.repository.workorder.TestRecordRepository;
import ir.negahdar.heli.repository.workorder.WorkOrderPartRepository;
import ir.negahdar.heli.repository.workorder.WorkOrderRepository;
import ir.negahdar.heli.repository.workorder.WorkOrderTaskLineRepository;
import ir.negahdar.heli.service.workorder.TestRecordService;
import ir.negahdar.heli.service.workorder.WorkOrderService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ir.negahdar.heli.service.program.impl.DueTransferServiceImpl;

@Service
@Transactional
public class WorkOrderServiceImpl implements WorkOrderService {

    // Validated lifecycle: Draft -> Open -> In Progress -> Awaiting Parts -> Pending Approval
    // -> Completed -> Verified; Cancelled from any non-terminal state.
    private static final Map<WorkOrderStatus, Set<WorkOrderStatus>> ALLOWED_TRANSITIONS = new EnumMap<>(WorkOrderStatus.class);

    /**
     * OPEN work-order statuses (automatic work-order generation, Wave 3):
     * every non-terminal status. COMPLETED, VERIFIED and CANCELLED are
     * terminal — see ALLOWED_TRANSITIONS above and the frontend's
     * open/closed split, which use the same boundary.
     */
    private static final Set<WorkOrderStatus> OPEN_STATUSES = Set.of(
            WorkOrderStatus.DRAFT, WorkOrderStatus.OPEN, WorkOrderStatus.IN_PROGRESS,
            WorkOrderStatus.AWAITING_PARTS, WorkOrderStatus.PENDING_APPROVAL);

    static {
        ALLOWED_TRANSITIONS.put(WorkOrderStatus.DRAFT, Set.of(WorkOrderStatus.OPEN, WorkOrderStatus.CANCELLED));
        ALLOWED_TRANSITIONS.put(WorkOrderStatus.OPEN, Set.of(WorkOrderStatus.IN_PROGRESS, WorkOrderStatus.AWAITING_PARTS, WorkOrderStatus.CANCELLED));
        ALLOWED_TRANSITIONS.put(WorkOrderStatus.IN_PROGRESS, Set.of(WorkOrderStatus.AWAITING_PARTS, WorkOrderStatus.PENDING_APPROVAL, WorkOrderStatus.COMPLETED, WorkOrderStatus.CANCELLED));
        ALLOWED_TRANSITIONS.put(WorkOrderStatus.AWAITING_PARTS, Set.of(WorkOrderStatus.IN_PROGRESS, WorkOrderStatus.CANCELLED));
        ALLOWED_TRANSITIONS.put(WorkOrderStatus.PENDING_APPROVAL, Set.of(WorkOrderStatus.COMPLETED, WorkOrderStatus.IN_PROGRESS, WorkOrderStatus.CANCELLED));
        ALLOWED_TRANSITIONS.put(WorkOrderStatus.COMPLETED, Set.of(WorkOrderStatus.VERIFIED));
        ALLOWED_TRANSITIONS.put(WorkOrderStatus.VERIFIED, Set.of());
        ALLOWED_TRANSITIONS.put(WorkOrderStatus.CANCELLED, Set.of());
    }

    private final WorkOrderRepository workOrderRepository;
    private final WorkOrderTaskLineRepository taskLineRepository;
    private final WorkOrderPartRepository workOrderPartRepository;
    private final ActivityCardRepository activityCardRepository;
    private final DefectRepository defectRepository;
    private final ProgramRepository programRepository;
    private final AssetService assetService;
    private final TestRecordRepository testRecordRepository;
    private final TestRecordService testRecordService;

    public WorkOrderServiceImpl(WorkOrderRepository workOrderRepository,
                                WorkOrderTaskLineRepository taskLineRepository,
                                WorkOrderPartRepository workOrderPartRepository,
                                ActivityCardRepository activityCardRepository,
                                DefectRepository defectRepository,
                                ProgramRepository programRepository,
                                AssetService assetService,
                                TestRecordRepository testRecordRepository,
                                TestRecordService testRecordService) {
        this.workOrderRepository = workOrderRepository;
        this.taskLineRepository = taskLineRepository;
        this.workOrderPartRepository = workOrderPartRepository;
        this.activityCardRepository = activityCardRepository;
        this.defectRepository = defectRepository;
        this.programRepository = programRepository;
        this.assetService = assetService;
        this.testRecordRepository = testRecordRepository;
        this.testRecordService = testRecordService;
    }

    @Transactional(readOnly = true)
    @Override
    public List<WorkOrderDto> list(Long assetId, WorkOrderStatus status) {
        List<WorkOrder> orders;
        if (assetId != null && status != null) {
            orders = workOrderRepository.findByAssetIdAndStatus(assetId, status);
        } else if (assetId != null) {
            orders = workOrderRepository.findByAssetId(assetId);
        } else {
            orders = workOrderRepository.findAll();
        }
        return orders.stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    @Override
    public WorkOrderDto getById(Long id) {
        return toDto(findById(id));
    }

    @Transactional(readOnly = true)
    @Override
    public WorkOrderDetailDto getDetail(Long id) {
        WorkOrder order = findById(id);
        List<WorkOrderTaskLineDto> lines = taskLineRepository
                .findByWorkOrderIdOrderBySequenceAsc(id).stream()
                .map(l -> new WorkOrderTaskLineDto(l.getId(), l.getWorkOrder().getId(),
                        l.getActivityCard() == null ? null : l.getActivityCard().getId(),
                        l.getSequence(), l.getTaskNumber(), l.getAtaChapter(),
                        l.getDescription(), l.getReference(), l.getEstManHours(), l.getStatus()))
                .toList();
        List<WorkOrderPartDto> parts = workOrderPartRepository.findByWorkOrderId(id).stream()
                .map(p -> new WorkOrderPartDto(p.getId(), p.getWorkOrder().getId(),
                        p.getPartNumber(), p.getQuantity(), p.getBatchNumber(), p.getReleaseCert(),
                        p.getPartRemoved() == null ? null : p.getPartRemoved().getSerialNumber(),
                        p.getPartInstalled() == null ? null : p.getPartInstalled().getSerialNumber()))
                .toList();
        List<DefectDto> defects = defectRepository.findByWorkOrderId(id).stream()
                .map(DefectDto::from).toList();
        List<TestRecordDto> tests = testRecordService.list(id, null);
        return new WorkOrderDetailDto(toDto(order), lines, parts, defects, tests);
    }

    @Override
    public WorkOrderDto create(WorkOrderRequest request) {
        if (workOrderRepository.findByWoNumber(request.woNumber()).isPresent()) {
            throw new InvalidStateException("Work order number already exists: " + request.woNumber());
        }
        WorkOrder order = new WorkOrder();
        order.setWoNumber(request.woNumber());
        order.setAsset(assetService.findById(request.assetId()));
        order.setType(request.type());
        order.setPriority(request.priority());
        order.setStatus(request.status() == null ? WorkOrderStatus.DRAFT : request.status());
        order.setSource(request.source());
        order.setStation(request.station());
        order.setPlannedStart(request.plannedStart());
        order.setPlannedFinish(request.plannedFinish());
        order.setEstHours(request.estHours());
        order.setActualHours(request.actualHours());
        order.setShop(request.shop());
        order.setOpenedDate(LocalDate.now());
        order.setCreatedAt(LocalDateTime.now());
        return toDto(workOrderRepository.save(order));
    }

    @Override
    public WorkOrderDto createForDefect(Defect defect) {
        WorkOrder order = new WorkOrder();
        order.setWoNumber(nextWoNumber());
        order.setAsset(defect.getAsset());
        order.setType(WorkOrderType.UNSCHEDULED);
        // A grounding X / circled X fault grounds the aircraft (AOG); any
        // other fault converted from -13 is routine work.
        order.setPriority(defect.getStatusSymbol() == StatusSymbol.X
                || defect.getStatusSymbol() == StatusSymbol.CIRCLED_X
                ? WorkOrderPriority.AOG : WorkOrderPriority.ROUTINE);
        order.setStatus(WorkOrderStatus.DRAFT);
        order.setSource(WorkOrderSource.PILOT_DEFECT);
        order.setOpenedDate(LocalDate.now());
        order.setCreatedAt(LocalDateTime.now());
        return toDto(workOrderRepository.save(order));
    }

    @Override
    public WorkOrderDto createForProgram(Program program) {
        Optional<WorkOrderDto> existing = findOpenForProgram(program.getId());
        if (existing.isPresent()) {
            return existing.get();
        }
        WorkOrder order = new WorkOrder();
        order.setWoNumber(nextWoNumber());
        order.setAsset(program.getAsset());
        order.setProgram(program);
        order.setType(WorkOrderType.SCHEDULED);
        // Planned program work, not a grounding fault: ROUTINE. (The Red X
        // defect the due-transfer engine writes for the same program is a
        // separate -13 record; converting that defect reuses this order.)
        order.setPriority(WorkOrderPriority.ROUTINE);
        order.setStatus(WorkOrderStatus.DRAFT);
        order.setSource(WorkOrderSource.SCHEDULED_PROGRAM);
        order.setOpenedDate(LocalDate.now());
        order.setCreatedAt(LocalDateTime.now());
        return toDto(workOrderRepository.save(order));
    }

    @Override
    public WorkOrderDto generateForProgram(Long programId) {
        Program program = programRepository.findById(programId)
                .orElseThrow(() -> new ResourceNotFoundException("Program not found: " + programId));
        if (program.getStatus() == ProgramStatus.SUSPENDED
                || program.getStatus() == ProgramStatus.COMPLETED) {
            throw new InvalidStateException("Work order cannot be generated from a "
                    + program.getStatus() + " program: " + program.getTitle());
        }
        if (!isDue(program)) {
            throw new InvalidStateException("Program is not due yet: " + program.getTitle());
        }
        return createForProgram(program);
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<WorkOrderDto> findOpenForProgram(Long programId) {
        return workOrderRepository.findByProgramIdAndStatusIn(programId, OPEN_STATUSES)
                .stream().findFirst().map(this::toDto);
    }

    /**
     * Due rule, mirroring DueTransferServiceImpl.isDue: the due date is
     * today or past, or the aircraft has flown up to (or past) the due
     * hours. A program with neither a due date nor due hours is never due.
     */
    private boolean isDue(Program program) {
        if (program.getNextDueDate() != null && !program.getNextDueDate().isAfter(LocalDate.now())) {
            return true;
        }
        BigDecimal totalHours = program.getAsset() == null ? null : program.getAsset().getTotalHours();
        return program.getNextDueHours() != null && totalHours != null
                && program.getNextDueHours().compareTo(totalHours) <= 0;
    }

    /**
     * Next free number of the form WO-XXXX: one past the highest existing
     * WO-&lt;digits&gt; number (other number formats are ignored) — same
     * pattern as the CANN-NNNN numbering in ComponentServiceImpl.
     */
    private String nextWoNumber() {
        int max = 0;
        for (WorkOrder o : workOrderRepository.findAll()) {
            String n = o.getWoNumber();
            if (n != null && n.matches("WO-\\d+")) {
                max = Math.max(max, Integer.parseInt(n.substring(3)));
            }
        }
        return String.format("WO-%04d", max + 1);
    }

    @Override
    public WorkOrderDto sendToShop(Long id, SendToShopRequest request) {
        WorkOrder order = findById(id);
        if (order.getStatus() != WorkOrderStatus.DRAFT) {
            throw new InvalidStateException("Only a DRAFT work order can be sent to a shop: "
                    + order.getWoNumber());
        }
        order.setShop(request.shop());
        order.setStatus(WorkOrderStatus.OPEN);
        return toDto(workOrderRepository.save(order));
    }

    @Override
    public WorkOrderDto updateStatus(Long id, WorkOrderStatusRequest request) {
        WorkOrder order = findById(id);
        WorkOrderStatus target = request.status();
        Set<WorkOrderStatus> allowed = ALLOWED_TRANSITIONS.getOrDefault(order.getStatus(), Set.of());
        if (!allowed.contains(target)) {
            throw new InvalidStateException("Invalid work order status transition: "
                    + order.getStatus() + " -> " + target);
        }
        // A work order is only VERIFIED when its repair result has been proven
        // by at least one passed test / TI record (DA Pam 95-4: no CRS without
        // inspection and, where required, a maintenance test flight).
        if (target == WorkOrderStatus.VERIFIED
                && !testRecordRepository.existsByWorkOrderIdAndResult(order.getId(), TestResult.PASS)) {
            throw new InvalidStateException("Work order cannot be verified: no passed test/TI record found for "
                    + order.getWoNumber());
        }
        order.setStatus(target);
        if (target == WorkOrderStatus.COMPLETED) {
            order.setClosedDate(LocalDate.now());
            if (request.crsBy() != null) {
                order.setCrsBy(request.crsBy());
            }
            order.setCrsDate(LocalDateTime.now());
        }
        if (target == WorkOrderStatus.VERIFIED && request.crsBy() != null && order.getCrsBy() == null) {
            order.setCrsBy(request.crsBy());
            order.setCrsDate(LocalDateTime.now());
        }
        return toDto(workOrderRepository.save(order));
    }

    @Transactional
    @Override
    public WorkOrderTaskLineDto addTaskLine(Long id, WorkOrderTaskLineRequest request) {
        WorkOrder order = findById(id);
        requireTaskLinesEditable(order);
        WorkOrderTaskLine line = new WorkOrderTaskLine();
        line.setWorkOrder(order);
        line.setActivityCard(resolveActivityCard(request.activityCardId()));
        line.setSequence(request.sequence());
        line.setTaskNumber(request.taskNumber());
        line.setAtaChapter(request.ataChapter());
        line.setDescription(request.description());
        line.setReference(request.reference());
        line.setEstManHours(request.estManHours());
        // The column is NOT NULL in V1; default a missing status to PENDING.
        line.setStatus(request.status() == null ? TaskLineStatus.PENDING : request.status());
        line.setCreatedAt(LocalDateTime.now());
        return toTaskLineDto(taskLineRepository.save(line));
    }

    @Transactional
    @Override
    public WorkOrderTaskLineDto updateTaskLine(Long id, Long lineId,
                                               WorkOrderTaskLineUpdateRequest request) {
        WorkOrder order = findById(id);
        requireTaskLinesEditable(order);
        WorkOrderTaskLine line = findTaskLine(id, lineId);
        if (request.activityCardId() != null) {
            line.setActivityCard(resolveActivityCard(request.activityCardId()));
        }
        if (request.sequence() != null) {
            line.setSequence(request.sequence());
        }
        if (request.taskNumber() != null) {
            line.setTaskNumber(request.taskNumber());
        }
        if (request.ataChapter() != null) {
            line.setAtaChapter(request.ataChapter());
        }
        if (request.description() != null) {
            line.setDescription(request.description());
        }
        if (request.reference() != null) {
            line.setReference(request.reference());
        }
        if (request.estManHours() != null) {
            line.setEstManHours(request.estManHours());
        }
        if (request.status() != null) {
            line.setStatus(request.status());
        }
        return toTaskLineDto(taskLineRepository.save(line));
    }

    @Transactional
    @Override
    public void deleteTaskLine(Long id, Long lineId) {
        WorkOrder order = findById(id);
        requireTaskLinesEditable(order);
        taskLineRepository.delete(findTaskLine(id, lineId));
    }

    /**
     * Task lines are part of the work itself: once the order is finished
     * (COMPLETED), verified (VERIFIED) or cancelled (CANCELLED) its lines
     * are frozen — changing them would rewrite a closed record.
     */
    private void requireTaskLinesEditable(WorkOrder order) {
        if (order.getStatus() == WorkOrderStatus.COMPLETED
                || order.getStatus() == WorkOrderStatus.VERIFIED
                || order.getStatus() == WorkOrderStatus.CANCELLED) {
            throw new InvalidStateException("Task lines cannot be changed on a "
                    + order.getStatus() + " work order: " + order.getWoNumber());
        }
    }

    private WorkOrderTaskLine findTaskLine(Long workOrderId, Long lineId) {
        WorkOrderTaskLine line = taskLineRepository.findById(lineId)
                .orElseThrow(() -> new ResourceNotFoundException("Task line not found: " + lineId));
        if (!line.getWorkOrder().getId().equals(workOrderId)) {
            throw new ResourceNotFoundException("Task line not found: " + lineId);
        }
        return line;
    }

    private ActivityCard resolveActivityCard(Long activityCardId) {
        if (activityCardId == null) {
            return null;
        }
        return activityCardRepository.findById(activityCardId)
                .orElseThrow(() -> new ResourceNotFoundException("Activity card not found: " + activityCardId));
    }

    private WorkOrderTaskLineDto toTaskLineDto(WorkOrderTaskLine line) {
        return new WorkOrderTaskLineDto(line.getId(), line.getWorkOrder().getId(),
                line.getActivityCard() == null ? null : line.getActivityCard().getId(),
                line.getSequence(), line.getTaskNumber(), line.getAtaChapter(),
                line.getDescription(), line.getReference(), line.getEstManHours(), line.getStatus());
    }

    @Override
    public WorkOrder findById(Long id) {
        return workOrderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Work order not found: " + id));
    }

    private WorkOrderDto toDto(WorkOrder o) {
        // The defect -> work-order link lives on defects (work_order_id);
        // show the linked fault in the list so a WO created from a defect
        // is recognisable as the work-order inbox entry for that fault.
        Defect linked = defectRepository.findByWorkOrderId(o.getId())
                .stream().findFirst().orElse(null);
        return new WorkOrderDto(o.getId(), o.getWoNumber(), o.getAsset().getId(),
                o.getAsset().getCode(),
                o.getType(), o.getPriority(), o.getStatus(), o.getSource(), o.getStation(),
                o.getPlannedStart(), o.getPlannedFinish(), o.getEstHours(), o.getActualHours(),
                o.getOpenedDate(), o.getClosedDate(), o.getCrsBy(), o.getCrsDate(),
                o.getShop(),
                linked == null ? null : linked.getId(),
                linked == null ? null : linked.getTitle(),
                o.getProgram() == null ? null : o.getProgram().getId(),
                o.getProgram() == null ? null : o.getProgram().getTitle());
    }
}
