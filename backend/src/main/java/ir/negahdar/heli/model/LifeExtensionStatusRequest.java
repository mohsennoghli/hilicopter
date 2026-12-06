package ir.negahdar.heli.model;

import jakarta.validation.constraints.NotNull;

public record LifeExtensionStatusRequest(
        @NotNull LifeExtensionStatus status) {
}
