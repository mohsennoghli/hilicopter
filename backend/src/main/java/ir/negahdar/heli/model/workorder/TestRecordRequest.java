package ir.negahdar.heli.model.workorder;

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
