package ir.negahdar.heli.workorder.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record WorkOrderRequest(
        @NotBlank @Size(max = 50) String woNumber,
        @NotNull Long assetId,
        @NotNull WorkOrderType type,
        @NotNull WorkOrderPriority priority,
        WorkOrderStatus status,
        @NotNull WorkOrderSource source,
        String station,
        LocalDateTime plannedStart,
        LocalDateTime plannedFinish,
        BigDecimal estHours,
        BigDecimal actualHours,
        String shop) {
}
