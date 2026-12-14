package ir.negahdar.heli.model.reference;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record FormHelpRequest(
        @Size(max = 200) String title,
        @NotBlank String body,
        @Size(max = 100) String updatedBy) {
}
