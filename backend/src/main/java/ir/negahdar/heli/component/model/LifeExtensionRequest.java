package ir.negahdar.heli.component.model;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

public record LifeExtensionRequest(
        @NotNull Long partId,
        BigDecimal newLimitHours,
        Integer newLimitCycles,
        LocalDate newLimitDate,
        String reason,
        @NotNull ExtensionBasis basis,
        String authority,
        String authorityReference,
        String approvedBy,
        LocalDate approvedDate,
        LocalDate effectiveDate,
        LifeExtensionStatus status) {
}
