package ir.negahdar.heli.model.flight;

import java.util.List;

public record FlightCrewDto(
        Long id,
        FlightCrewRole role,
        String name) {
}
