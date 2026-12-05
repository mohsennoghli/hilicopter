package ir.negahdar.heli.dto;

import ir.negahdar.heli.model.WorkOrderPriority;
import ir.negahdar.heli.model.WorkOrderSource;
import ir.negahdar.heli.model.WorkOrderStatus;
import ir.negahdar.heli.model.WorkOrderType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record WorkOrderDto(
        Long id,
        String woNumber,
        Long helicopterId,
        String helicopterCode,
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
        LocalDateTime crsDate) {
}
