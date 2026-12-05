package ir.negahdar.heli.service;

import ir.negahdar.heli.dto.WorkOrderDto;
import ir.negahdar.heli.dto.WorkOrderRequest;
import ir.negahdar.heli.dto.WorkOrderStatusRequest;
import ir.negahdar.heli.exception.InvalidStateException;
import ir.negahdar.heli.exception.ResourceNotFoundException;
import ir.negahdar.heli.model.WorkOrder;
import ir.negahdar.heli.model.WorkOrderStatus;
import ir.negahdar.heli.repository.WorkOrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
@Transactional
public class WorkOrderService {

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
    private final HelicopterService helicopterService;

    public WorkOrderService(WorkOrderRepository workOrderRepository, HelicopterService helicopterService) {
        this.workOrderRepository = workOrderRepository;
        this.helicopterService = helicopterService;
    }

    @Transactional(readOnly = true)
    public List<WorkOrderDto> list(Long helicopterId, WorkOrderStatus status) {
        List<WorkOrder> orders;
        if (helicopterId != null && status != null) {
            orders = workOrderRepository.findByHelicopterIdAndStatus(helicopterId, status);
        } else if (helicopterId != null) {
            orders = workOrderRepository.findByHelicopterId(helicopterId);
        } else {
            orders = workOrderRepository.findAll();
        }
        return orders.stream().map(this::toDto).toList();
    }

    @Transactional(readOnly = true)
    public WorkOrderDto getById(Long id) {
        return toDto(findById(id));
    }

    public WorkOrderDto create(WorkOrderRequest request) {
        if (workOrderRepository.findByWoNumber(request.woNumber()).isPresent()) {
            throw new InvalidStateException("Work order number already exists: " + request.woNumber());
        }
        WorkOrder order = new WorkOrder();
        order.setWoNumber(request.woNumber());
        order.setHelicopter(helicopterService.findById(request.helicopterId()));
        order.setType(request.type());
        order.setPriority(request.priority());
        order.setStatus(request.status() == null ? WorkOrderStatus.DRAFT : request.status());
        order.setSource(request.source());
        order.setStation(request.station());
        order.setPlannedStart(request.plannedStart());
        order.setPlannedFinish(request.plannedFinish());
        order.setEstHours(request.estHours());
        order.setActualHours(request.actualHours());
        order.setOpenedDate(LocalDate.now());
        order.setCreatedAt(LocalDateTime.now());
        return toDto(workOrderRepository.save(order));
    }

    public WorkOrderDto updateStatus(Long id, WorkOrderStatusRequest request) {
        WorkOrder order = findById(id);
        WorkOrderStatus target = request.status();
        Set<WorkOrderStatus> allowed = ALLOWED_TRANSITIONS.getOrDefault(order.getStatus(), Set.of());
        if (!allowed.contains(target)) {
            throw new InvalidStateException("Invalid work order status transition: "
                    + order.getStatus() + " -> " + target);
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

    public WorkOrder findById(Long id) {
        return workOrderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Work order not found: " + id));
    }

    public WorkOrderDto toDto(WorkOrder o) {
        return new WorkOrderDto(o.getId(), o.getWoNumber(), o.getHelicopter().getId(),
                o.getHelicopter().getCode(),
                o.getType(), o.getPriority(), o.getStatus(), o.getSource(), o.getStation(),
                o.getPlannedStart(), o.getPlannedFinish(), o.getEstHours(), o.getActualHours(),
                o.getOpenedDate(), o.getClosedDate(), o.getCrsBy(), o.getCrsDate());
    }
}
