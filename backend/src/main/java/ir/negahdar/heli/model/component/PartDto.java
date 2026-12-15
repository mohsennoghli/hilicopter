package ir.negahdar.heli.model.component;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PartDto(
        Long id,
        String partNumber,
        String serialNumber,
        String nomenclature,
        String manufacturer,
        PartStatus status,
        BigDecimal lifeLimitHours,
        Integer lifeLimitCycles,
        LocalDate lifeLimitDate,
        Boolean lifeLimited,
        BigDecimal tsnHours,
        Integer csnCycles,
        String assemblyName,
        String assemblyPosition,
        /** Aircraft the part is installed on (via its assembly); null in store. */
        Long assetId) {
}
