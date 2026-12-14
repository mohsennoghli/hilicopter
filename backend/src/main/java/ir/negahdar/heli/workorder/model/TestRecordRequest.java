package ir.negahdar.heli.workorder.model;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record TestRecordRequest(
        @NotNull Long workOrderId,
        Long defectId,
        @NotNull TestType testType,
        String performedBy,
        String testedBy,
        String inspector,
        @NotNull TestResult result,
        String remarks,
        LocalDate testDate) {
}
