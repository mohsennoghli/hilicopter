package ir.negahdar.heli.workorder.model;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

/**
 * Partial-update request for one work-order task line. Every field is
 * optional; a field left null is left unchanged. The activity-card link
 * cannot be cleared with this request (null means "unchanged").
 */
public record WorkOrderTaskLineUpdateRequest(
        Long activityCardId,
        @Min(1) Integer sequence,
        @Size(max = 50) String taskNumber,
        @Size(max = 10) String ataChapter,
        String description,
        @Size(max = 200) String reference,
        @DecimalMin("0.0") BigDecimal estManHours,
        TaskLineStatus status) {
}
