package ir.negahdar.heli.model.program;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

public record ActivityCardRequest(
        @NotBlank @Size(max = 50) String taskNumber,
        @NotBlank @Size(max = 10) String ataChapter,
        @NotBlank @Size(max = 200) String title,
        String description,
        String reference,
        BigDecimal estManHours,
        @NotNull ActivityCardSource source,
        @Size(max = 50) String aircraftType,
        LocalDate createdDate) {
}
