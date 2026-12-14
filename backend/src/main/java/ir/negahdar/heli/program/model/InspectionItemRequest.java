package ir.negahdar.heli.program.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record InspectionItemRequest(
        @NotBlank @Size(max = 500) String description,
        String referenceCode,
        BigDecimal frequencyHours,
        Integer frequencyDays,
        Integer frequencyWeek,
        Integer frequencyMonth,
        Integer frequencyYear) {
}
