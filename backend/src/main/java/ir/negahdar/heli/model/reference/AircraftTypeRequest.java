package ir.negahdar.heli.model.reference;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record AircraftTypeRequest(
        @NotBlank @Pattern(regexp = "[0-9]{10}",
                message = "Modreska code must be exactly 10 digits") String code,
        @NotBlank @Size(max = 100) String name) {
}
