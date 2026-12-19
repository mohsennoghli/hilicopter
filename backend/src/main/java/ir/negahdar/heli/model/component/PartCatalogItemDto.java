package ir.negahdar.heli.model.component;

import java.math.BigDecimal;

public record PartCatalogItemDto(
        Long id,
        String aircraftTypeCode,
        String aircraftTypeName,
        String partNumber,
        String nomenclature,
        String manufacturer,
        BigDecimal lifeLimitHours,
        Integer lifeLimitCycles,
        String assemblyName,
        String position) {
}
