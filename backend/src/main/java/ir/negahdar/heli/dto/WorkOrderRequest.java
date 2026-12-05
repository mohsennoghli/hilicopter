package ir.negahdar.heli.dto;

import ir.negahdar.heli.model.WorkOrderPriority;
import ir.negahdar.heli.model.WorkOrderSource;
import ir.negahdar.heli.model.WorkOrderStatus;
import ir.negahdar.heli.model.WorkOrderType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record WorkOrderRequest(
        @NotBlank @Size(max = 50) String woNumber,
        @NotNull Long helicopterId,
        @NotNull WorkOrderType type,
        @NotNull WorkOrderPriority priority,
        WorkOrderStatus status,
        @NotNull WorkOrderSource source,
        String station,
        LocalDateTime plannedStart,
        LocalDateTime plannedFinish,
        BigDecimal estHours,
        BigDecimal actualHours) {
}
