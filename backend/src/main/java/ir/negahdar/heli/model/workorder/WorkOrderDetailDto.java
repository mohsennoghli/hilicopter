package ir.negahdar.heli.model.workorder;

import ir.negahdar.heli.model.defect.DefectDto;
import java.util.List;

/**
 * Full work-order (DA Form 2408) detail: the header, its task lines
 * (from the activity cards), the parts fitted/removed, the faults it
 * corrects, and the test/TI records that prove the repair result — the
 * records a CRS (certificate of release to service) rests on.
 */
public record WorkOrderDetailDto(
        WorkOrderDto workOrder,
        List<WorkOrderTaskLineDto> taskLines,
        List<WorkOrderPartDto> parts,
        List<DefectDto> defects,
        List<TestRecordDto> testRecords) {
}
