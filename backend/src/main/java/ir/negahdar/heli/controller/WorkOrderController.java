package ir.negahdar.heli.controller;

import ir.negahdar.heli.dto.WorkOrderDto;
import ir.negahdar.heli.dto.WorkOrderRequest;
import ir.negahdar.heli.dto.WorkOrderStatusRequest;
import ir.negahdar.heli.model.WorkOrderStatus;
import ir.negahdar.heli.service.WorkOrderService;
import jakarta.validation.Valid;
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

import java.util.List;

@RestController
@RequestMapping("/api/work-orders")
public class WorkOrderController {

    private final WorkOrderService workOrderService;

    public WorkOrderController(WorkOrderService workOrderService) {
        this.workOrderService = workOrderService;
    }

    @GetMapping
    public List<WorkOrderDto> list(@RequestParam(required = false) Long helicopterId,
                                   @RequestParam(required = false) WorkOrderStatus status) {
        return workOrderService.list(helicopterId, status);
    }

    @GetMapping("/{id}")
    public WorkOrderDto getById(@PathVariable Long id) {
        return workOrderService.getById(id);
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
}
