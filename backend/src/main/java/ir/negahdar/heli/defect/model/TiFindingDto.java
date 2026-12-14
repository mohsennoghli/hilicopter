package ir.negahdar.heli.defect.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import ir.negahdar.heli.program.model.InspectionContext;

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
