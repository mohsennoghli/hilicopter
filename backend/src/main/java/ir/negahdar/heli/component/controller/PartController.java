package ir.negahdar.heli.component.controller;

import ir.negahdar.heli.component.model.PartDto;
import ir.negahdar.heli.component.model.PartRequest;
import ir.negahdar.heli.component.service.ComponentService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/parts")
public class PartController {

    private final ComponentService componentService;

    public PartController(ComponentService componentService) {
        this.componentService = componentService;
    }

    @GetMapping
    public List<PartDto> list(@RequestParam(required = false) Boolean lifeLimited,
                              @RequestParam(required = false) Long assetId) {
        if (assetId != null) {
            return componentService.listPartsByAsset(assetId);
        }
        return componentService.listParts(lifeLimited);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PartDto create(@Valid @RequestBody PartRequest request) {
        return componentService.createPart(request);
    }
}
