package ir.negahdar.heli.flight.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record FlightRecordDto(
        Long id,
        Long assetId,
        String assetCode,
        LocalDate flightDate,
        String tailNumber,
        String serialNumber,
        String model,
        String organization,
        String station,
        Integer flightHours,
        Integer flightMinutes,
        Integer landings,
        Integer autoRotations,
        Integer hotStarts,
        String engine1Serial,
        String engine2Serial,
        BigDecimal engine1Hours,
        BigDecimal engine2Hours,
        FlightRecordStatus status,
        List<FlightCrewDto> crew) {

    public static FlightRecordDto from(FlightRecord r, List<FlightCrewDto> crew) {
        return new FlightRecordDto(r.getId(), r.getAsset().getId(), r.getAsset().getCode(),
                r.getFlightDate(), r.getTailNumber(), r.getSerialNumber(), r.getModel(),
                r.getOrganization(), r.getStation(), r.getFlightHours(), r.getFlightMinutes(),
                r.getLandings(), r.getAutoRotations(), r.getHotStarts(),
                r.getEngine1Serial(), r.getEngine2Serial(), r.getEngine1Hours(), r.getEngine2Hours(),
                r.getStatus(), crew);
    }
}
