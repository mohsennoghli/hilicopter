package ir.negahdar.heli.flight;

import java.util.List;

public record FlightCrewDto(
        Long id,
        FlightCrewRole role,
        String name) {
}
