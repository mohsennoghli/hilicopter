package ir.negahdar.heli.unititem.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record AssetDetailDto(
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
        long openDefects,
        List<AssemblyDto> assemblies) {
}
