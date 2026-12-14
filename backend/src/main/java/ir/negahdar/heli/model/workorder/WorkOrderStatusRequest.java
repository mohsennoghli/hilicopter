package ir.negahdar.heli.model.workorder;

import jakarta.validation.constraints.NotNull;

public record WorkOrderStatusRequest(
        @NotNull WorkOrderStatus status,
        String crsBy) {
}
