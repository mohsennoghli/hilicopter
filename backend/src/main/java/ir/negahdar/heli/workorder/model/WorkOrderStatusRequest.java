package ir.negahdar.heli.workorder.model;

import jakarta.validation.constraints.NotNull;

public record WorkOrderStatusRequest(
        @NotNull WorkOrderStatus status,
        String crsBy) {
}
