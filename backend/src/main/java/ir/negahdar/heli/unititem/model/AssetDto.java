package ir.negahdar.heli.unititem.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public record AssetDto(
        Long id,
        String code,
        String name,
        String type,
        String serialNumber,
        String registration,
        AssetStatus status,
        BigDecimal totalHours,
        Integer totalCycles,
        Integer totalLandings,
        LocalDate nextMaintenanceDue,
        long openDefects) {
}
