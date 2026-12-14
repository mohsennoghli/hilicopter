package ir.negahdar.heli.directive.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record AdSbRecordRequest(
        Long assetId,
        Long partId,
        @NotBlank @Size(max = 100) String referenceNumber,
        @NotBlank @Size(max = 200) String title,
        @NotNull AdSbType type,
        String applicability,
        LocalDate dueDate,
        AdSbStatus status) {
}
