package ir.negahdar.heli.flight.model;

import ir.negahdar.heli.program.model.DueTransferResult;
import java.math.BigDecimal;

/** Outcome of Save_EndDay (CH-17): the closed record, what the due-transfer engine created, and the aircraft's new totals. */
public record EndDayResult(
        FlightRecordDto flightRecord,
        DueTransferResult transfer,
        BigDecimal totalHours,
        Integer totalLandings,
        Integer totalCycles) {
}
