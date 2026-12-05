package ir.negahdar.heli.workorder;

import jakarta.validation.constraints.NotNull;

public record WorkOrderStatusRequest(
        @NotNull WorkOrderStatus status,
        String crsBy) {
}
