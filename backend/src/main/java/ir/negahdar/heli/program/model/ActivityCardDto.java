package ir.negahdar.heli.program.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ActivityCardDto(
        Long id,
        String taskNumber,
        String ataChapter,
        String title,
        String description,
        String reference,
        BigDecimal estManHours,
        ActivityCardSource source,
        LocalDate createdDate,
        String applicableTypes,
        String sourceRef) {
}
