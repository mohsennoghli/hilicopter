package ir.negahdar.heli.program.controller;

import ir.negahdar.heli.program.model.InspectionItemDto;
import ir.negahdar.heli.program.model.InspectionItemRequest;
import ir.negahdar.heli.program.service.InspectionItemService;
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
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inspection-items")
public class InspectionItemController {

    private final InspectionItemService inspectionItemService;

    public InspectionItemController(InspectionItemService inspectionItemService) {
        this.inspectionItemService = inspectionItemService;
    }

    @GetMapping
    public List<InspectionItemDto> list() {
        return inspectionItemService.listInspectionItems();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InspectionItemDto create(@Valid @RequestBody InspectionItemRequest request) {
        return inspectionItemService.createInspectionItem(request);
    }

    @PutMapping("/{id}")
    public InspectionItemDto update(@PathVariable Long id,
                                    @Valid @RequestBody InspectionItemRequest request) {
        return inspectionItemService.updateInspectionItem(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        inspectionItemService.deleteInspectionItem(id);
    }
}
