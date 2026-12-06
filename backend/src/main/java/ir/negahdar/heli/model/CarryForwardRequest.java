package ir.negahdar.heli.model;

import java.time.LocalDate;

public record CarryForwardRequest(
        String reason,
        LocalDate carriedFromDate) {
}
