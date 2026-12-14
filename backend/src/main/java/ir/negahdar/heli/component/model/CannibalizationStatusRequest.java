package ir.negahdar.heli.component.model;

import jakarta.validation.constraints.NotNull;

/** Request body for PATCH /api/cannibalizations/{id}/status. */
public record CannibalizationStatusRequest(
        @NotNull CannibalizationStatus status) {
}
