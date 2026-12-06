package ir.negahdar.heli.workorder.controller;

import ir.negahdar.heli.workorder.model.TestRecordDto;
import ir.negahdar.heli.workorder.model.TestRecordRequest;
import ir.negahdar.heli.workorder.service.TestRecordService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test-records")
public class TestRecordController {

    private final TestRecordService testRecordService;

    public TestRecordController(TestRecordService testRecordService) {
        this.testRecordService = testRecordService;
    }

    @GetMapping
    public List<TestRecordDto> list(@RequestParam(required = false) Long workOrderId,
                                    @RequestParam(required = false) Long defectId) {
        return testRecordService.list(workOrderId, defectId);
    }

    @GetMapping("/{id}")
    public TestRecordDto getById(@PathVariable Long id) {
        return testRecordService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TestRecordDto create(@Valid @RequestBody TestRecordRequest request) {
        return testRecordService.create(request);
    }
}
