package ir.negahdar.heli.workorder.controller;

import ir.negahdar.heli.workorder.model.SendToShopRequest;
import ir.negahdar.heli.workorder.model.WorkOrderDetailDto;
import ir.negahdar.heli.workorder.model.WorkOrderDto;
import ir.negahdar.heli.workorder.model.WorkOrderRequest;
import ir.negahdar.heli.workorder.model.WorkOrderStatus;
import ir.negahdar.heli.workorder.model.WorkOrderStatusRequest;
import ir.negahdar.heli.workorder.service.WorkOrderService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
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
}
