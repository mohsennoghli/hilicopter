package ir.negahdar.heli.model.workorder;

import java.math.BigDecimal;

public record WorkOrderTaskLineDto(
        Long id,
        Long workOrderId,
        Long activityCardId,
        Integer sequence,
        String taskNumber,
        String ataChapter,
        String description,
        String reference,
        BigDecimal estManHours,
        TaskLineStatus status) {
}
