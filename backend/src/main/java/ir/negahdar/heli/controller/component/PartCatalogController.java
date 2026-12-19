package ir.negahdar.heli.controller.component;

import ir.negahdar.heli.model.component.PartCatalogItemDto;
import ir.negahdar.heli.model.component.PartCatalogItemRequest;
import ir.negahdar.heli.service.component.PartCatalogService;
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

/** Parts bank: catalog parts per aircraft type (Modreska code). */
@RestController
@RequestMapping("/api/part-catalog")
public class PartCatalogController {

    private final PartCatalogService partCatalogService;

    public PartCatalogController(PartCatalogService partCatalogService) {
        this.partCatalogService = partCatalogService;
    }

    @GetMapping
    public List<PartCatalogItemDto> list(
            @RequestParam(required = false) String typeCode,
            @RequestParam(required = false) String typeName) {
        return partCatalogService.listPartCatalog(typeCode, typeName);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PartCatalogItemDto create(@Valid @RequestBody PartCatalogItemRequest request) {
        return partCatalogService.createPartCatalogItem(request);
    }

    @PutMapping("/{id}")
    public PartCatalogItemDto update(@PathVariable Long id,
                                     @Valid @RequestBody PartCatalogItemRequest request) {
        return partCatalogService.updatePartCatalogItem(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        partCatalogService.deletePartCatalogItem(id);
    }
}
