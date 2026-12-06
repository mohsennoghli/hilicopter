package ir.negahdar.heli.defect.model;

import ir.negahdar.heli.common.StatusSymbol;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public record DefectDto(
        Long id,
        Long assetId,
        String assetCode,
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
        MaintenanceActionCode actionCode,
        String actionText,
        String correctedBy,
        MaintenanceCategory correctingCategory,
        BigDecimal correctingManHours,
        LocalDate correctedDate,
        String tiPid,
        BigDecimal tiManHours,
        Boolean inspOk,
        DefectSourceType sourceType,
        Long sourceId,
        Boolean grounding,
        String symbolAssignedBy,
        LocalDate symbolAssignedDate,
        Long form13Id,
        String workOrderNumber,
        Long carriedForwardToForm13Id) {

    /** Shared mapping used by the defect module and by work-order detail. */
    public static DefectDto from(Defect d) {
        return new DefectDto(d.getId(), d.getAsset().getId(), d.getAsset().getCode(),
                d.getPart() == null ? null : d.getPart().getId(),
                d.getTitle(), d.getDescription(), d.getAtaChapter(), d.getStatusSymbol(),
                d.getStatus(), d.getReportedBy(), d.getFlightHoursAtReport(),
                d.getFlightCyclesAtReport(), d.getReportedDate(),
                d.getWorkOrder() == null ? null : d.getWorkOrder().getId(),
                d.getWhenDiscovered(), d.getHowRecognized(), d.getMalfunctionEffect(),
                d.getSystemCode(), d.getWuc(), d.getFunctionalGroupCode(),
                d.getDelayReason(), d.getTimeDiscovered(), d.getCorrosionFlag(),
                d.getActionCode(), d.getActionText(), d.getCorrectedBy(),
                d.getCorrectingCategory(), d.getCorrectingManHours(),
                d.getCorrectedDate(), d.getTiPid(), d.getTiManHours(), d.getInspOk(),
                d.getSourceType(), d.getSourceId(), d.getGrounding(),
                d.getSymbolAssignedBy(), d.getSymbolAssignedDate(),
                d.getForm13() == null ? null : d.getForm13().getId(),
                d.getWorkOrder() == null ? null : d.getWorkOrder().getWoNumber(),
                d.getCarriedForwardTo() == null || d.getCarriedForwardTo().getForm13() == null
                        ? null : d.getCarriedForwardTo().getForm13().getId());
    }
}
