package ir.negahdar.heli.defect.model;

import java.time.LocalDate;

public record CarryForwardRequest(
        String reason,
        LocalDate carriedFromDate) {
}
