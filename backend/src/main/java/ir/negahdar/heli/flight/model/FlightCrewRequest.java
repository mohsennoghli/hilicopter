package ir.negahdar.heli.flight.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record FlightCrewRequest(
        @NotNull FlightCrewRole role,
        @NotBlank String name) {
}
