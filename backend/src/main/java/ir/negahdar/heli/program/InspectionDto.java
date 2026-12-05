package ir.negahdar.heli.program;


import java.math.BigDecimal;
import java.time.LocalDate;

public record InspectionDto(
        Long id,
        Long assetId,
        String title,
        String description,
        BigDecimal intervalHours,
        Integer intervalDays,
        LocalDate lastDoneDate,
        LocalDate nextDueDate,
        InspectionStatus status) {
}
