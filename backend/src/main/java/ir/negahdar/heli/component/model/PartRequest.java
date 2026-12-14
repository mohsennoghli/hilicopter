package ir.negahdar.heli.component.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Sub-assembly part registration: serial number and life limits of a serialized part. */
public record PartRequest(
        @NotNull Long assemblyId,
        @NotBlank @Size(max = 100) String partNumber,
        @NotBlank @Size(max = 100) String serialNumber,
        @NotBlank @Size(max = 200) String nomenclature,
        @Size(max = 100) String manufacturer,
        PartStatus status,
        BigDecimal tsnHours,
        Integer csnCycles,
        BigDecimal tsoHours,
        BigDecimal lifeLimitHours,
        Integer lifeLimitCycles,
        LocalDate lifeLimitDate,
        @Size(max = 100) String releaseCertNumber,
        LocalDate installedDate) {
}
