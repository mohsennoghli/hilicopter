package ir.negahdar.heli.program.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record InspectionTemplateRequest(
        @NotBlank @Size(max = 100) String helicopterModel,
        @NotNull Long inspectionItemId,
        String referenceCode,
        BigDecimal frequencyHours,
        Integer frequencyDays,
        Integer frequencyWeek,
        Integer frequencyMonth,
        Integer frequencyYear) {
}
