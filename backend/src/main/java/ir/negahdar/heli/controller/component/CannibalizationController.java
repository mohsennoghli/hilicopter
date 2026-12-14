package ir.negahdar.heli.controller.component;

import ir.negahdar.heli.model.component.CannibalizationDto;
import ir.negahdar.heli.model.component.CannibalizationRequest;
import ir.negahdar.heli.model.component.CannibalizationStatusRequest;
import ir.negahdar.heli.service.component.ComponentService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cannibalizations")
public class CannibalizationController {

    private final ComponentService componentService;

    public CannibalizationController(ComponentService componentService) {
        this.componentService = componentService;
    }

    @GetMapping
    public List<CannibalizationDto> list(@RequestParam(required = false) Long assetId) {
        return componentService.listCannibalizations(assetId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CannibalizationDto create(@Valid @RequestBody CannibalizationRequest request) {
        return componentService.createCannibalization(request);
    }

    @PatchMapping("/{id}/status")
    public CannibalizationDto updateStatus(@PathVariable Long id,
                                           @Valid @RequestBody CannibalizationStatusRequest request) {
        return componentService.updateCannibalizationStatus(id, request);
    }
}
