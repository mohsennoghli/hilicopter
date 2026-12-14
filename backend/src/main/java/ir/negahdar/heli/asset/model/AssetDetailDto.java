package ir.negahdar.heli.asset.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import ir.negahdar.heli.component.model.AssemblyDto;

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
