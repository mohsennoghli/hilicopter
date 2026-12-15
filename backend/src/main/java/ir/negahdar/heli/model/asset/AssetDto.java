package ir.negahdar.heli.model.asset;

import java.math.BigDecimal;
import java.time.LocalDate;

public record AssetDto(
        Long id,
        String code,
        String name,
        String type,
        String serialNumber,
        String registration,
        String location,
        AssetStatus status,
        BigDecimal totalHours,
        Integer totalCycles,
        Integer totalLandings,
        LocalDate nextMaintenanceDue,
        long openDefects) {
}
