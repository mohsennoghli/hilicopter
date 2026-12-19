package ir.negahdar.heli.model.component;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record PartCatalogItemRequest(
        @NotBlank @Pattern(regexp = "[0-9]{10}",
                message = "Modreska code must be exactly 10 digits") String aircraftTypeCode,
        @NotBlank @Size(max = 100) String partNumber,
        @NotBlank @Size(max = 200) String nomenclature,
        @Size(max = 100) String manufacturer,
        BigDecimal lifeLimitHours,
        Integer lifeLimitCycles,
        @Size(max = 200) String assemblyName,
        @Size(max = 100) String position) {
}
