package ir.negahdar.heli.reference.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ReferenceRequest(
        @NotBlank @Size(max = 50) String referenceCode,
        @Size(max = 200) String fileName,
        String fileSummary) {
}
