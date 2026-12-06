package ir.negahdar.heli.program.model;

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
        InspectionStatus status,
        String referenceCode,
        Long referenceId,
        Integer frequencyWeek,
        Integer frequencyMonth,
        Integer frequencyYear,
        BigDecimal nextDueHours,
        Integer nextDueLanding,
        String engineSerial,
        Long itemInspectionId,
        String dueChangeAuthorization,
        LocalDate dueChangeDate,
        String dueChangedBy,
        VisitType visitType,
        BigDecimal pmpIntervalHours,
        BigDecimal lastDoneHours) {
}
