package ir.negahdar.heli.program.model;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

public record InspectionRequest(
        @NotNull Long assetId,
        String title,
        String description,
        BigDecimal intervalHours,
        Integer intervalDays,
        Integer frequencyWeek,
        Integer frequencyMonth,
        Integer frequencyYear,
        LocalDate lastDoneDate,
        LocalDate nextDueDate,
        BigDecimal nextDueHours,
        Integer nextDueLanding,
        String engineSerial,
        String referenceCode,
        Long itemInspectionId,
        String status,
        String visitType,
        BigDecimal pmpIntervalHours) {
}
