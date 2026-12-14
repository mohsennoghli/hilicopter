package ir.negahdar.heli.component.model;

import jakarta.validation.constraints.NotNull;

public record LifeExtensionStatusRequest(
        @NotNull LifeExtensionStatus status) {
}
