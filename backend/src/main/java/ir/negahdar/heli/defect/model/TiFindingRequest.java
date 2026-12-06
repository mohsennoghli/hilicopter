package ir.negahdar.heli.defect.model;

import java.math.BigDecimal;

public record TiFindingRequest(
        String organization,
        String typeInspection,
        InspectionContext inspectionContext,
        String findings,
        String tiPid,
        BigDecimal tiManHours,
        Boolean inspOk) {
}
