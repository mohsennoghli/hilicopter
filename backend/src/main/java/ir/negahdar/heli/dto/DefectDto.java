package ir.negahdar.heli.dto;

import ir.negahdar.heli.model.DefectStatus;
import ir.negahdar.heli.model.StatusSymbol;

import java.math.BigDecimal;
import java.time.LocalDate;

public record DefectDto(
        Long id,
        Long helicopterId,
        String helicopterCode,
        Long partId,
        String title,
        String description,
        String ataChapter,
        StatusSymbol statusSymbol,
        DefectStatus status,
        String reportedBy,
        BigDecimal flightHoursAtReport,
        Integer flightCyclesAtReport,
        LocalDate reportedDate,
        Long workOrderId) {
}
