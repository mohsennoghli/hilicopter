package ir.negahdar.heli.program.controller;

import ir.negahdar.heli.program.model.InspectionCompleteRequest;
import ir.negahdar.heli.program.model.InspectionDto;
import ir.negahdar.heli.program.model.InspectionRequest;
import ir.negahdar.heli.program.model.InspectionUpdateRequest;
import ir.negahdar.heli.program.service.ProgramService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inspections")
public class InspectionController {

    private final ProgramService programService;

    public InspectionController(ProgramService programService) {
        this.programService = programService;
    }

    @GetMapping
    public List<InspectionDto> list(@RequestParam(required = false) Long assetId) {
        return programService.listInspections(assetId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InspectionDto create(@Valid @RequestBody InspectionRequest request) {
        return programService.createInspection(request);
    }

    @PutMapping("/{id}")
    public InspectionDto update(@PathVariable Long id,
                                @Valid @RequestBody InspectionUpdateRequest request) {
        return programService.updateInspection(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        programService.deleteInspection(id);
    }

    /** Complete a form -18 inspection (CH-11): {actualHours?, actualDate?}. */
    @PostMapping("/{id}/complete")
    public InspectionDto complete(@PathVariable Long id,
                                  @RequestBody(required = false) InspectionCompleteRequest request) {
        return programService.completeInspection(id, request);
    }
}
