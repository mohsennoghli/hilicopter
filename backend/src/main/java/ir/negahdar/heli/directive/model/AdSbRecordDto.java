package ir.negahdar.heli.directive.model;

import java.time.LocalDate;

public record AdSbRecordDto(
        Long id,
        Long assetId,
        String assetCode,
        Long partId,
        String partSerialNumber,
        String referenceNumber,
        String title,
        AdSbType type,
        String applicability,
        LocalDate dueDate,
        AdSbStatus status) {
}
