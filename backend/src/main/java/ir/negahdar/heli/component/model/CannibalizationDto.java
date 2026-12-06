package ir.negahdar.heli.component.model;

import java.time.LocalDate;

public record CannibalizationDto(
        Long id,
        String cannibalizationNumber,
        String donorAssetCode,
        String receivingAssetCode,
        String partNumber,
        String partSerialNumber,
        String partNomenclature,
        String reason,
        String authorizationBy,
        LocalDate authorizedDate,
        CannibalizationStatus status,
        LocalDate removedDate,
        LocalDate installedDate) {
}
