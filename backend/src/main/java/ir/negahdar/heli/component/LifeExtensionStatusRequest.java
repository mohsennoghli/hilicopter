package ir.negahdar.heli.component;

import jakarta.validation.constraints.NotNull;

public record LifeExtensionStatusRequest(
        @NotNull LifeExtensionStatus status) {
}
