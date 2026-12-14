package ir.negahdar.heli.model.defect;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import ir.negahdar.heli.model.program.InspectionContext;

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
