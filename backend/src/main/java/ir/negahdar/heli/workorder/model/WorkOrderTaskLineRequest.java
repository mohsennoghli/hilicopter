package ir.negahdar.heli.workorder.model;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

/** Create request for one work-order task line (form 2408 task line). */
public record WorkOrderTaskLineRequest(
        Long activityCardId,
        @NotNull @Min(1) Integer sequence,
        @Size(max = 50) String taskNumber,
        @Size(max = 10) String ataChapter,
        String description,
        @Size(max = 200) String reference,
        @DecimalMin("0.0") BigDecimal estManHours,
        TaskLineStatus status) {
}
