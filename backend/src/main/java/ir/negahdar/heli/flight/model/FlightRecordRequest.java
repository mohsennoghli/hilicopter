package ir.negahdar.heli.flight.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/** Create a form 12-2408 flight record (CH-16). Tail number, serial number and model default to the aircraft's own values when omitted. */
public record FlightRecordRequest(
        @NotNull Long assetId,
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
