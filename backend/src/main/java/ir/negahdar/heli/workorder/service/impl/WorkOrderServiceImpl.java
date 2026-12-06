package ir.negahdar.heli.workorder.service.impl;

import ir.negahdar.heli.common.StatusSymbol;
import ir.negahdar.heli.common.exception.InvalidStateException;
import ir.negahdar.heli.common.exception.ResourceNotFoundException;
import ir.negahdar.heli.component.service.impl.ComponentServiceImpl;
import ir.negahdar.heli.defect.model.Defect;
import ir.negahdar.heli.defect.model.DefectDto;
import ir.negahdar.heli.defect.repository.DefectRepository;
import ir.negahdar.heli.unititem.service.AssetService;
import ir.negahdar.heli.workorder.model.SendToShopRequest;
import ir.negahdar.heli.workorder.model.TestRecordDto;
import ir.negahdar.heli.workorder.model.TestResult;
import ir.negahdar.heli.workorder.model.WorkOrder;
import ir.negahdar.heli.workorder.model.WorkOrderDetailDto;
import ir.negahdar.heli.workorder.model.WorkOrderDto;
import ir.negahdar.heli.workorder.model.WorkOrderPartDto;
import ir.negahdar.heli.workorder.model.WorkOrderPriority;
import ir.negahdar.heli.workorder.model.WorkOrderRequest;
import ir.negahdar.heli.workorder.model.WorkOrderSource;
import ir.negahdar.heli.workorder.model.WorkOrderStatus;
import ir.negahdar.heli.workorder.model.WorkOrderStatusRequest;
import ir.negahdar.heli.workorder.model.WorkOrderTaskLineDto;
import ir.negahdar.heli.workorder.model.WorkOrderType;
import ir.negahdar.heli.workorder.repository.TestRecordRepository;
import ir.negahdar.heli.workorder.repository.WorkOrderPartRepository;
import ir.negahdar.heli.workorder.repository.WorkOrderRepository;
import ir.negahdar.heli.workorder.repository.WorkOrderTaskLineRepository;
import ir.negahdar.heli.workorder.service.TestRecordService;
import ir.negahdar.heli.workorder.service.WorkOrderService;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class WorkOrderServiceImpl implements WorkOrderService {

    // Validated lifecycle: Draft -> Open -> In Progress -> Awaiting Parts -> Pending Approval
    // -> Completed -> Verified; Cancelled from any non-terminal state.
    private static final Map<WorkOrderStatus, Set<WorkOrderStatus>> ALLOWED_TRANSITIONS = new EnumMap<>(WorkOrderStatus.class);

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
    private final DefectRepository defectRepository;
    private final AssetService assetService;
    private final TestRecordRepository testRecordRepository;
    private final TestRecordService testRecordService;

    public WorkOrderServiceImpl(WorkOrderRepository workOrderRepository,
                                WorkOrderTaskLineRepository taskLineRepository,
                                WorkOrderPartRepository workOrderPartRepository,
                                DefectRepository defectRepository,
                                AssetService assetService,
                                TestRecordRepository testRecordRepository,
                                TestRecordService testRecordService) {
        this.workOrderRepository = workOrderRepository;
        this.taskLineRepository = taskLineRepository;
        this.workOrderPartRepository = workOrderPartRepository;
        this.defectRepository = defectRepository;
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

    @Override
    public WorkOrder findById(Long id) {
        return workOrderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Work order not found: " + id));
    }

    private WorkOrderDto toDto(WorkOrder o) {
        // The defect -> work-order link lives on defects (work_order_id);
        // show the linked fault in the list so a WO created from a defect
        // is recognisable as the work-order inbox entry for that fault.
        ir.negahdar.heli.defect.Defect linked = defectRepository.findByWorkOrderId(o.getId())
                .stream().findFirst().orElse(null);
        return new WorkOrderDto(o.getId(), o.getWoNumber(), o.getAsset().getId(),
                o.getAsset().getCode(),
                o.getType(), o.getPriority(), o.getStatus(), o.getSource(), o.getStation(),
                o.getPlannedStart(), o.getPlannedFinish(), o.getEstHours(), o.getActualHours(),
                o.getOpenedDate(), o.getClosedDate(), o.getCrsBy(), o.getCrsDate(),
                o.getShop(),
                linked == null ? null : linked.getId(),
                linked == null ? null : linked.getTitle());
    }
}
