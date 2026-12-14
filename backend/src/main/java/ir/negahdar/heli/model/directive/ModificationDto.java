package ir.negahdar.heli.model.directive;

import java.time.LocalDate;

public record ModificationDto(
        Long id,
        Long assetId,
        String modificationNumber,
        String title,
        String mwoReference,
        ComplianceStatus complianceStatus,
        LocalDate appliedDate) {
}
