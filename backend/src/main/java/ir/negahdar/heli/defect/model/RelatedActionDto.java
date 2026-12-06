package ir.negahdar.heli.defect.model;

import ir.negahdar.heli.common.StatusSymbol;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record RelatedActionDto(
        Long id,
        Long defectId,
        Integer lineNo,
        StatusSymbol staSymbol,
        String relatedActionText,
        String actionText,
        String performerPid,
        MaintenanceCategory category,
        BigDecimal mmh,
        boolean staInitialled,
        Boolean satisfactory,
        LocalDateTime createdAt) {
}
