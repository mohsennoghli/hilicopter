package ir.negahdar.heli.unititem;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record HelicopterDetailDto(
        Long id,
        String code,
        String type,
        String serialNumber,
        String registration,
        HelicopterStatus status,
        BigDecimal totalHours,
        Integer totalCycles,
        Integer totalLandings,
        LocalDate nextMaintenanceDue,
        long openDefects,
        List<AssemblyDto> assemblies) {
}
