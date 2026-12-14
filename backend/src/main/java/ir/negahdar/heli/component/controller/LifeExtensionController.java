package ir.negahdar.heli.component.controller;

import ir.negahdar.heli.component.model.LifeExtensionDto;
import ir.negahdar.heli.component.model.LifeExtensionRequest;
import ir.negahdar.heli.component.model.LifeExtensionStatusRequest;
import ir.negahdar.heli.component.service.LifeExtensionService;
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
@RequestMapping("/api/life-extensions")
public class LifeExtensionController {

    private final LifeExtensionService lifeExtensionService;

    public LifeExtensionController(LifeExtensionService lifeExtensionService) {
        this.lifeExtensionService = lifeExtensionService;
    }

    @GetMapping
    public List<LifeExtensionDto> list(@RequestParam(required = false) Long partId,
                                       @RequestParam(required = false) Long assetId) {
        return lifeExtensionService.list(partId, assetId);
    }

    @GetMapping("/{id}")
    public LifeExtensionDto getById(@PathVariable Long id) {
        return lifeExtensionService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LifeExtensionDto create(@Valid @RequestBody LifeExtensionRequest request) {
        return lifeExtensionService.create(request);
    }

    @PatchMapping("/{id}")
    public LifeExtensionDto updateStatus(@PathVariable Long id,
                                         @Valid @RequestBody LifeExtensionStatusRequest request) {
        return lifeExtensionService.updateStatus(id, request);
    }
}
