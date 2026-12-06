package ir.negahdar.heli.model;

import java.util.List;

public record FlightCrewDto(
        Long id,
        FlightCrewRole role,
        String name) {
}
