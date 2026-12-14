package ir.negahdar.heli.model.defect;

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
