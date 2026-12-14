package ir.negahdar.heli.model.component;

import jakarta.validation.constraints.NotNull;

/** Request body for PATCH /api/cannibalizations/{id}/status. */
public record CannibalizationStatusRequest(
        @NotNull CannibalizationStatus status) {
}
