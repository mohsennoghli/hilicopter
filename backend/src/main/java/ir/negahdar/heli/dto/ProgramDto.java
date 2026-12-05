package ir.negahdar.heli.dto;

import ir.negahdar.heli.model.ProgramStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ProgramDto(
        Long id,
        Long helicopterId,
        Long activityCardId,
        String title,
        BigDecimal intervalHours,
        Integer intervalCycles,
        Integer intervalDays,
        BigDecimal lastDoneHours,
        LocalDate lastDoneDate,
        BigDecimal nextDueHours,
        LocalDate nextDueDate,
        ProgramStatus status) {
}
