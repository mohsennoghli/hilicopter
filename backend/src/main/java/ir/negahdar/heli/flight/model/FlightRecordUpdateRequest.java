package ir.negahdar.heli.flight.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Edit a form 12-2408 flight record (CH-16). Only the last record of an
 * aircraft can be edited — the service enforces that, and refuses a
 * CLOSED record. The aircraft itself never changes here. The crew list
 * replaces the previous crew wholesale.
 */
public record FlightRecordUpdateRequest(
        LocalDate flightDate,
        String tailNumber,
        String serialNumber,
        String model,
        String organization,
        String station,
        @NotNull @Min(0) Integer flightHours,
        @NotNull @Min(0) @Max(60) Integer flightMinutes,
        @Min(0) Integer landings,
        @Min(0) Integer autoRotations,
        @Min(0) Integer hotStarts,
        String engine1Serial,
        String engine2Serial,
        BigDecimal engine1Hours,
        BigDecimal engine2Hours,
        @Valid List<FlightCrewRequest> crew) {
}
