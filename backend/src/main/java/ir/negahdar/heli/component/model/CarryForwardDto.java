package ir.negahdar.heli.component.model;

import ir.negahdar.heli.common.StatusSymbol;
import java.time.LocalDate;

public record CarryForwardDto(
        Long id,
        String assetCode,
        String defectTitle,
        String reason,
        LocalDate carriedFromDate,
        StatusSymbol statusSymbol,
        CarryForwardStatus status,
        LocalDate createdDate) {
}
