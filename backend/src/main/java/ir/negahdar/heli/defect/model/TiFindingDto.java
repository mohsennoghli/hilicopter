package ir.negahdar.heli.defect.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TiFindingDto(
        Long id,
        Long defectId,
        String organization,
        String typeInspection,
        InspectionContext inspectionContext,
        String findings,
        String tiPid,
        BigDecimal tiManHours,
        Boolean inspOk,
        LocalDateTime createdAt) {
}
