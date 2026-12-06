package ir.negahdar.heli.defect.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

public record CorrectRequest(
        @NotNull MaintenanceActionCode actionCode,
        String actionText,
        @NotBlank String correctedBy,
        MaintenanceCategory category,
        BigDecimal manHours,
        @NotNull LocalDate correctedDate,
        String tiPid,
        BigDecimal tiManHours,
        Boolean inspOk) {
}
