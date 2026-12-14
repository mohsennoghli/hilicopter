package ir.negahdar.heli.model.defect;

import java.math.BigDecimal;
import ir.negahdar.heli.model.program.InspectionContext;

public record TiFindingRequest(
        String organization,
        String typeInspection,
        InspectionContext inspectionContext,
        String findings,
        String tiPid,
        BigDecimal tiManHours,
        Boolean inspOk) {
}
