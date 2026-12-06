package ir.negahdar.heli.component.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public record LifeExtensionDto(
        Long id,
        Long partId,
        String partNumber,
        String partSerialNumber,
        String partNomenclature,
        BigDecimal previousLimitHours,
        Integer previousLimitCycles,
        LocalDate previousLimitDate,
        BigDecimal newLimitHours,
        Integer newLimitCycles,
        LocalDate newLimitDate,
        String reason,
        ExtensionBasis basis,
        String authority,
        String authorityReference,
        String approvedBy,
        LocalDate approvedDate,
        LocalDate effectiveDate,
        LifeExtensionStatus status) {
}
