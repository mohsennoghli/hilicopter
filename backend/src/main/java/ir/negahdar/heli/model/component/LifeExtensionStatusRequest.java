package ir.negahdar.heli.model.component;

import jakarta.validation.constraints.NotNull;

public record LifeExtensionStatusRequest(
        @NotNull LifeExtensionStatus status) {
}
