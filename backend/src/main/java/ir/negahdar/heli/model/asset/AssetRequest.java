package ir.negahdar.heli.model.asset;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

/** New-asset (helicopter) registration: the user enters the code — it must be unique. */
public record AssetRequest(
        @NotBlank @Size(max = 50) String code,
        @NotBlank @Size(max = 200) String name,
        @NotBlank @Size(max = 100) String type,
        @NotBlank @Size(max = 100) String serialNumber,
        @Size(max = 20) String registration,
        @Size(max = 100) String location,
        AssetStatus status,
        BigDecimal totalHours,
        Integer totalCycles,
        LocalDate nextMaintenanceDue) {
}
