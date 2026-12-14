package ir.negahdar.heli.controller.workorder;

import ir.negahdar.heli.model.workorder.SendToShopRequest;
import ir.negahdar.heli.model.workorder.WorkOrderDetailDto;
import ir.negahdar.heli.model.workorder.WorkOrderDto;
import ir.negahdar.heli.model.workorder.WorkOrderRequest;
import ir.negahdar.heli.model.workorder.WorkOrderStatus;
import ir.negahdar.heli.model.workorder.WorkOrderStatusRequest;
import ir.negahdar.heli.model.workorder.WorkOrderTaskLineDto;
import ir.negahdar.heli.model.workorder.WorkOrderTaskLineRequest;
import ir.negahdar.heli.model.workorder.WorkOrderTaskLineUpdateRequest;
import ir.negahdar.heli.service.workorder.WorkOrderService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/work-orders")
public class WorkOrderController {

    private final WorkOrderService workOrderService;

    public WorkOrderController(WorkOrderService workOrderService) {
        this.workOrderService = workOrderService;
    }

    @GetMapping
    public List<WorkOrderDto> list(@RequestParam(required = false) Long assetId,
                                   @RequestParam(required = false) WorkOrderStatus status) {
        return workOrderService.list(assetId, status);
    }

    @GetMapping("/{id}")
    public WorkOrderDto getById(@PathVariable Long id) {
        return workOrderService.getById(id);
    }

    @GetMapping("/{id}/detail")
    public WorkOrderDetailDto getDetail(@PathVariable Long id) {
        return workOrderService.getDetail(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public WorkOrderDto create(@Valid @RequestBody WorkOrderRequest request) {
        return workOrderService.create(request);
    }

    /**
     * Automatic work-order generation (Wave 3), manual trigger: generate
     * a DRAFT work order from a due -16 program. Get-or-create — when
     * the program already has an OPEN work order, that order is returned
     * and nothing is created, so the button can never duplicate. Refuses
     * (409) when the program is not due yet or is SUSPENDED / COMPLETED.
     */
    @PostMapping("/from-program/{programId}")
    public WorkOrderDto generateForProgram(@PathVariable Long programId) {
        return workOrderService.generateForProgram(programId);
    }

    @PatchMapping("/{id}")
    public WorkOrderDto updateStatus(@PathVariable Long id,
                                     @Valid @RequestBody WorkOrderStatusRequest request) {
        return workOrderService.updateStatus(id, request);
    }

    /** Phase D (CH-24): "send to shop" — record the shop and move a DRAFT order to OPEN. */
    @PostMapping("/{id}/send-to-shop")
    public WorkOrderDto sendToShop(@PathVariable Long id,
                                   @Valid @RequestBody SendToShopRequest request) {
        return workOrderService.sendToShop(id, request);
    }

    @PostMapping("/{id}/task-lines")
    @ResponseStatus(HttpStatus.CREATED)
    public WorkOrderTaskLineDto addTaskLine(@PathVariable Long id,
                                            @Valid @RequestBody WorkOrderTaskLineRequest request) {
        return workOrderService.addTaskLine(id, request);
    }

    @PatchMapping("/{id}/task-lines/{lineId}")
    public WorkOrderTaskLineDto updateTaskLine(@PathVariable Long id,
                                               @PathVariable Long lineId,
                                               @Valid @RequestBody WorkOrderTaskLineUpdateRequest request) {
        return workOrderService.updateTaskLine(id, lineId, request);
    }

    @DeleteMapping("/{id}/task-lines/{lineId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTaskLine(@PathVariable Long id, @PathVariable Long lineId) {
        workOrderService.deleteTaskLine(id, lineId);
    }
}
