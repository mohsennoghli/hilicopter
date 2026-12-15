package ir.negahdar.heli.controller.component;

import ir.negahdar.heli.model.component.AssemblyDto;
import ir.negahdar.heli.model.component.AssemblyRequest;
import ir.negahdar.heli.service.component.ComponentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** Assemblies and sub-assemblies of a helicopter (configuration tree). */
@RestController
@RequestMapping("/api/assemblies")
public class AssemblyController {

    private final ComponentService componentService;

    public AssemblyController(ComponentService componentService) {
        this.componentService = componentService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AssemblyDto create(@Valid @RequestBody AssemblyRequest request) {
        return componentService.createAssembly(request);
    }

    @PutMapping("/{id}")
    public AssemblyDto update(@PathVariable Long id, @Valid @RequestBody AssemblyRequest request) {
        return componentService.updateAssembly(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        componentService.deleteAssembly(id);
    }
}
