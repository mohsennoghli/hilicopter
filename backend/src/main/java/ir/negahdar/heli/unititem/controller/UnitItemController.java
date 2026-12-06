package ir.negahdar.heli.unititem.controller;

import ir.negahdar.heli.unititem.model.AssetDetailDto;
import ir.negahdar.heli.unititem.model.AssetDto;
import ir.negahdar.heli.unititem.model.AssetRequest;
import ir.negahdar.heli.unititem.model.HistoricalRecordDto;
import ir.negahdar.heli.unititem.model.LogbookEntryDto;
import ir.negahdar.heli.unititem.service.AssetService;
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
@RequestMapping("/api/unit-items")
public class UnitItemController {

    private final AssetService assetService;

    public UnitItemController(AssetService assetService) {
        this.assetService = assetService;
    }

    @GetMapping
    public List<AssetDto> list() {
        return assetService.listAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AssetDto create(@Valid @RequestBody AssetRequest request) {
        return assetService.create(request);
    }

    @GetMapping("/search")
    public List<AssetDto> search(@RequestParam("q") String q) {
        return assetService.search(q);
    }

    @GetMapping("/{id}")
    public AssetDetailDto getById(@PathVariable Long id) {
        return assetService.getDetailById(id);
    }

    @GetMapping("/{id}/logbook")
    public List<LogbookEntryDto> logbook(@PathVariable Long id) {
        return assetService.logbook(id);
    }

    @GetMapping("/{id}/history")
    public List<HistoricalRecordDto> history(@PathVariable Long id) {
        return assetService.history(id);
    }
}
