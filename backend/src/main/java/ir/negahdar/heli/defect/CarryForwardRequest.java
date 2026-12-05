package ir.negahdar.heli.defect;

import java.time.LocalDate;

public record CarryForwardRequest(
        String reason,
        LocalDate carriedFromDate) {
}
