package ir.negahdar.heli.defect.model;

import ir.negahdar.heli.common.StatusSymbol;
import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;

public record RelatedActionRequest(
        Integer lineNo,
        StatusSymbol staSymbol,
        @NotBlank String relatedActionText,
        String actionText,
        String performerPid,
        MaintenanceCategory category,
        BigDecimal mmh,
        Boolean staInitialled,
        Boolean satisfactory) {
}
