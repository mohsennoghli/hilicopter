package ir.negahdar.heli.directive.model;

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
