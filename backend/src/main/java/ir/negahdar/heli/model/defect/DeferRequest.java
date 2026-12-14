package ir.negahdar.heli.model.defect;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record DeferRequest(
        @NotBlank String reasonForDelay,
        @NotBlank String authorisedBy,
        @NotNull LocalDate reEnterByDate,
        String transferredBy,
        DeferredReasonType reasonType) {
}
