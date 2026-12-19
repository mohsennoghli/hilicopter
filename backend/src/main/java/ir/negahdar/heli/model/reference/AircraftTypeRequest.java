package ir.negahdar.heli.model.reference;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record AircraftTypeRequest(
        @NotBlank @Pattern(regexp = "[0-9]{10}",
                message = "Modreska code must be exactly 10 digits") String code,
        // 50, not 100: activity_cards.aircraft_type is VARCHAR(50), so a
        // longer registry name could not be stored on a card (or renamed
        // onto one) and would break the central definition.
        @NotBlank @Size(max = 50,
                message = "Aircraft type name must be at most 50 characters") String name,
        @Size(max = 100) String manufacturer,
        @Size(max = 100) String role,
        @Min(1) @Max(4) Integer engineCount,
        @Size(max = 500) String description) {
}
