package ir.negahdar.heli.program.controller;

import ir.negahdar.heli.program.model.InspectionTemplateDto;
import ir.negahdar.heli.program.model.InspectionTemplateRequest;
import ir.negahdar.heli.program.model.TemplateApplyResult;
import ir.negahdar.heli.program.service.InspectionTemplateService;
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
@RequestMapping("/api/inspection-templates")
public class InspectionTemplateController {

    private final InspectionTemplateService inspectionTemplateService;

    public InspectionTemplateController(InspectionTemplateService inspectionTemplateService) {
        this.inspectionTemplateService = inspectionTemplateService;
    }

    @GetMapping
    public List<InspectionTemplateDto> list(@RequestParam(required = false) String model) {
        return inspectionTemplateService.listInspectionTemplates(model);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InspectionTemplateDto create(@Valid @RequestBody InspectionTemplateRequest request) {
        return inspectionTemplateService.createInspectionTemplate(request);
    }

    @PutMapping("/{id}")
    public InspectionTemplateDto update(@PathVariable Long id,
                                        @Valid @RequestBody InspectionTemplateRequest request) {
        return inspectionTemplateService.updateInspectionTemplate(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        inspectionTemplateService.deleteInspectionTemplate(id);
    }

    /** Apply one template row to one aircraft; reports created vs skipped (CH-38). */
    @PostMapping("/{id}/apply")
    public TemplateApplyResult apply(@PathVariable Long id,
                                     @RequestParam Long assetId) {
        return inspectionTemplateService.applyToAsset(id, assetId);
    }
}
