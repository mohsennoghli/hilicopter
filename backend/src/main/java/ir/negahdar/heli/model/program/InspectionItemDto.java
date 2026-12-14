package ir.negahdar.heli.model.program;

import java.math.BigDecimal;

public record InspectionItemDto(
        Long id,
        String description,
        String referenceCode,
        Long referenceId,
        BigDecimal frequencyHours,
        Integer frequencyDays,
        Integer frequencyWeek,
        Integer frequencyMonth,
        Integer frequencyYear) {
}
