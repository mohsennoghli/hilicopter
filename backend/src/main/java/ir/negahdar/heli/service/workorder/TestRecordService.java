package ir.negahdar.heli.service.workorder;

import ir.negahdar.heli.model.workorder.TestRecordDto;
import ir.negahdar.heli.model.workorder.TestRecordRequest;
import java.util.List;

/** Test / TI records proving repair results. A TI inspection is only valid
 *  when the inspector is independent of the person who did the work. */
public interface TestRecordService {

    List<TestRecordDto> list(Long workOrderId, Long defectId);

    TestRecordDto getById(Long id);

    TestRecordDto create(TestRecordRequest request);
}
