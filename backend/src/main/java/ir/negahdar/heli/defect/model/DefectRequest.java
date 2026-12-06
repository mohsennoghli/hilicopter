package ir.negahdar.heli.defect.model;

import ir.negahdar.heli.common.StatusSymbol;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public record DefectRequest(
        @NotNull Long assetId,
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
        Long workOrderId,
        WhenDiscoveredCode whenDiscovered,
        HowRecognizedCode howRecognized,
        MalfunctionEffectCode malfunctionEffect,
        SystemCode systemCode,
        String wuc,
        String functionalGroupCode,
        String delayReason,
        LocalTime timeDiscovered,
        Boolean corrosionFlag,
        DefectSourceType sourceType,
        Long sourceId,
        Boolean grounding) {
}
