package ir.negahdar.heli.workorder.model;

import java.time.LocalDate;

public record TestRecordDto(
        Long id,
        Long workOrderId,
        String woNumber,
        Long defectId,
        String defectTitle,
        TestType testType,
        String performedBy,
        String testedBy,
        String inspector,
        TestResult result,
        String remarks,
        LocalDate testDate) {
}
