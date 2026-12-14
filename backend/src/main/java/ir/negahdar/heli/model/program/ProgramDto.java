package ir.negahdar.heli.model.program;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ProgramDto(
        Long id,
        Long assetId,
        Long activityCardId,
        String title,
        BigDecimal intervalHours,
        Integer intervalCycles,
        Integer intervalDays,
        BigDecimal lastDoneHours,
        LocalDate lastDoneDate,
        BigDecimal nextDueHours,
        LocalDate nextDueDate,
        ProgramStatus status,
        VisitType visitType) {
}
