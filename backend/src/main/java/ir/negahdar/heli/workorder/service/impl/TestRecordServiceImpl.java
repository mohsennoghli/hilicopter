package ir.negahdar.heli.workorder.service.impl;

import ir.negahdar.heli.common.exception.InvalidStateException;
import ir.negahdar.heli.common.exception.ResourceNotFoundException;
import ir.negahdar.heli.defect.model.Defect;
import ir.negahdar.heli.defect.repository.DefectRepository;
import ir.negahdar.heli.workorder.model.TestRecord;
import ir.negahdar.heli.workorder.model.TestRecordDto;
import ir.negahdar.heli.workorder.model.TestRecordRequest;
import ir.negahdar.heli.workorder.model.TestType;
import ir.negahdar.heli.workorder.repository.TestRecordRepository;
import ir.negahdar.heli.workorder.repository.WorkOrderRepository;
import ir.negahdar.heli.workorder.service.TestRecordService;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class TestRecordServiceImpl implements TestRecordService {

    private final TestRecordRepository testRecordRepository;
    private final WorkOrderRepository workOrderRepository;
    private final DefectRepository defectRepository;

    public TestRecordServiceImpl(TestRecordRepository testRecordRepository,
                                 WorkOrderRepository workOrderRepository,
                                 DefectRepository defectRepository) {
        this.testRecordRepository = testRecordRepository;
        this.workOrderRepository = workOrderRepository;
        this.defectRepository = defectRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<TestRecordDto> list(Long workOrderId, Long defectId) {
        List<TestRecord> records;
        if (workOrderId != null) {
            records = testRecordRepository.findByWorkOrderId(workOrderId);
        } else if (defectId != null) {
            records = testRecordRepository.findByDefectId(defectId);
        } else {
            records = testRecordRepository.findAll();
        }
        return records.stream().map(this::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public TestRecordDto getById(Long id) {
        return toDto(findById(id));
    }

    @Override
    public TestRecordDto create(TestRecordRequest request) {
        // TI independence rule (DA Pam 95-4): the technical inspector who signs
        // off a repair must not be the person who performed the repair work.
        if (request.testType() == TestType.TI_INSPECTION) {
            if (request.inspector() == null || request.inspector().isBlank()) {
                throw new InvalidStateException("TI inspection requires an inspector");
            }
            if (request.performedBy() != null && !request.performedBy().isBlank()
                    && request.performedBy().trim().equalsIgnoreCase(request.inspector().trim())) {
                throw new InvalidStateException(
                        "TI inspector must not be the person who performed the repair work");
            }
        }
        TestRecord record = new TestRecord();
        record.setWorkOrder(workOrderRepository.findById(request.workOrderId())
                .orElseThrow(() -> new ResourceNotFoundException("Work order not found: " + request.workOrderId())));
        if (request.defectId() != null) {
            record.setDefect(defectRepository.findById(request.defectId())
                    .orElseThrow(() -> new ResourceNotFoundException("Defect not found: " + request.defectId())));
        }
        record.setTestType(request.testType());
        record.setPerformedBy(request.performedBy());
        record.setTestedBy(request.testedBy());
        record.setInspector(request.inspector());
        record.setResult(request.result());
        record.setRemarks(request.remarks());
        record.setTestDate(request.testDate() == null ? LocalDate.now() : request.testDate());
        record.setCreatedAt(LocalDateTime.now());
        return toDto(testRecordRepository.save(record));
    }

    private TestRecord findById(Long id) {
        return testRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Test record not found: " + id));
    }

    private TestRecordDto toDto(TestRecord r) {
        return new TestRecordDto(r.getId(), r.getWorkOrder().getId(), r.getWorkOrder().getWoNumber(),
                r.getDefect() == null ? null : r.getDefect().getId(),
                r.getDefect() == null ? null : r.getDefect().getTitle(),
                r.getTestType(), r.getPerformedBy(), r.getTestedBy(), r.getInspector(),
                r.getResult(), r.getRemarks(), r.getTestDate());
    }
}
