package ir.negahdar.heli.model.workorder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record WorkOrderDto(
        Long id,
        String woNumber,
        Long assetId,
        String assetCode,
        WorkOrderType type,
        WorkOrderPriority priority,
        WorkOrderStatus status,
        WorkOrderSource source,
        String station,
        LocalDateTime plannedStart,
        LocalDateTime plannedFinish,
        BigDecimal estHours,
        BigDecimal actualHours,
        LocalDate openedDate,
        LocalDate closedDate,
        String crsBy,
        LocalDateTime crsDate,
        String shop,
        Long defectId,
        String defectTitle,
        /** -16 program this order was generated from (V21), if any. */
        Long programId,
        String programTitle) {
}
