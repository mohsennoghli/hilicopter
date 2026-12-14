package ir.negahdar.heli.model.asset;

import java.math.BigDecimal;

public record EngineDto(
        Long id,
        Long assetId,
        Integer engineNumber,
        String serialNumber,
        BigDecimal totalHours,
        Integer totalCycles) {
}
