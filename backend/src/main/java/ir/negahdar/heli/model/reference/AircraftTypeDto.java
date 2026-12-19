package ir.negahdar.heli.model.reference;

public record AircraftTypeDto(Long id, String code, String name,
        String manufacturer, String role, Integer engineCount,
        String description) {
}
