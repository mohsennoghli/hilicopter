package ir.negahdar.heli.model.asset;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import ir.negahdar.heli.model.component.AssemblyDto;

public record AssetDetailDto(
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
        long openDefects,
        List<AssemblyDto> assemblies) {
}
