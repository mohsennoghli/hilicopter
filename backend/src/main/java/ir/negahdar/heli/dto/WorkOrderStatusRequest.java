package ir.negahdar.heli.dto;

import ir.negahdar.heli.model.WorkOrderStatus;
import jakarta.validation.constraints.NotNull;

public record WorkOrderStatusRequest(
        @NotNull WorkOrderStatus status,
        String crsBy) {
}
