package ir.negahdar.heli.unititem.model;

import java.math.BigDecimal;

public record EngineDto(
        Long id,
        Long assetId,
        Integer engineNumber,
        String serialNumber,
        BigDecimal totalHours,
        Integer totalCycles) {
}
