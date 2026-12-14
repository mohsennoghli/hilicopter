package ir.negahdar.heli.program.model;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Complete a form -18 inspection (CH-11). Both fields are optional:
 * actualHours defaults to the aircraft's current total hours and
 * actualDate defaults to today.
 */
public record InspectionCompleteRequest(
        BigDecimal actualHours,
        LocalDate actualDate) {
}
