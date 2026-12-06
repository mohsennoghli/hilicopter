package ir.negahdar.heli.model;

public record WorkOrderPartDto(
        Long id,
        Long workOrderId,
        String partNumber,
        Integer quantity,
        String batchNumber,
        String releaseCert,
        String removedSerial,
        String installedSerial) {
}
