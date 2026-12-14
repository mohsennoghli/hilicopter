package ir.negahdar.heli.defect.model;

import java.time.LocalDate;
import java.util.List;

/**
 * One Form -13 record with its defects and disposition counts. A defect
 * is dispositioned when it is CLOSED (corrected, via a work order when
 * one exists), IN_14 (transferred to form -14) or CARRIED_FORWARD
 * (carried forward to the next -13); OPEN, IN_PROGRESS and DEFERRED are
 * still open work.
 */
public record Form13RecordDto(
        Long id,
        Long assetId,
        String assetCode,
        String assetType,
        String assetSerial,
        String assetRegistration,
        Form13Status status,
        LocalDate openedDate,
        LocalDate closedDate,
        String remarks,
        List<DefectDto> defects,
        long openCount,
        long correctedViaWorkOrderCount,
        long transferredTo14Count,
        long closedCount) {

    public static Form13RecordDto from(Form13Record r, List<DefectDto> defects) {
        long open = defects.stream()
                .filter(d -> d.status() == DefectStatus.OPEN
                        || d.status() == DefectStatus.IN_PROGRESS
                        || d.status() == DefectStatus.DEFERRED)
                .count();
        long correctedViaWorkOrder = defects.stream()
                .filter(d -> d.status() == DefectStatus.CLOSED && d.workOrderId() != null)
                .count();
        long transferredTo14 = defects.stream()
                .filter(d -> d.status() == DefectStatus.IN_14)
                .count();
        long closed = defects.stream()
                .filter(d -> d.status() == DefectStatus.CLOSED)
                .count();
        return new Form13RecordDto(r.getId(), r.getAsset().getId(), r.getAsset().getCode(),
                r.getAsset().getType(), r.getAsset().getSerialNumber(), r.getAsset().getRegistration(),
                r.getStatus(), r.getOpenedDate(), r.getClosedDate(), r.getRemarks(),
                defects, open, correctedViaWorkOrder, transferredTo14, closed);
    }
}
