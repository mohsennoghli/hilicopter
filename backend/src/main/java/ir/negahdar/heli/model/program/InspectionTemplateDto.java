package ir.negahdar.heli.model.program;

import java.math.BigDecimal;

public record InspectionTemplateDto(
        Long id,
        String helicopterModel,
        Long inspectionItemId,
        String itemDescription,
        String referenceCode,
        Long referenceId,
        BigDecimal frequencyHours,
        Integer frequencyDays,
        Integer frequencyWeek,
        Integer frequencyMonth,
        Integer frequencyYear) {
}
