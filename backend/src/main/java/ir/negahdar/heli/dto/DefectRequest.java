package ir.negahdar.heli.dto;

import ir.negahdar.heli.model.DefectStatus;
import ir.negahdar.heli.model.StatusSymbol;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

public record DefectRequest(
        @NotNull Long helicopterId,
        Long partId,
        @NotBlank @Size(max = 200) String title,
        String description,
        @NotBlank @Size(max = 10) String ataChapter,
        @NotNull StatusSymbol statusSymbol,
        @NotNull DefectStatus status,
        String reportedBy,
        BigDecimal flightHoursAtReport,
        Integer flightCyclesAtReport,
        LocalDate reportedDate,
        Long workOrderId) {
}
