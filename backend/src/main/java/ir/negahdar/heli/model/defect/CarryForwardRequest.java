package ir.negahdar.heli.model.defect;

import java.time.LocalDate;

public record CarryForwardRequest(
        String reason,
        LocalDate carriedFromDate) {
}
