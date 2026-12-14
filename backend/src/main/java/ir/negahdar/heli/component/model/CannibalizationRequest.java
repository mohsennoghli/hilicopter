package ir.negahdar.heli.component.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

/** Cannibalization record: a serviceable part is taken from a donor aircraft for a receiving aircraft. */
public record CannibalizationRequest(
        @NotNull Long donorAssetId,
        @NotNull Long receivingAssetId,
        @NotNull Long partId,
        @Size(max = 50) String cannibalizationNumber,
        String reason,
        @Size(max = 100) String authorizationBy,
        LocalDate authorizedDate,
        CannibalizationStatus status,
        LocalDate removedDate,
        LocalDate installedDate) {
}
