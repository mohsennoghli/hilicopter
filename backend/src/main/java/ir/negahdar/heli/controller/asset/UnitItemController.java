package ir.negahdar.heli.controller.asset;

import ir.negahdar.heli.model.asset.AssetDetailDto;
import ir.negahdar.heli.model.asset.AssetDto;
import ir.negahdar.heli.model.asset.AssetRequest;
import ir.negahdar.heli.model.asset.AssetUpdateRequest;
import ir.negahdar.heli.model.asset.HistoricalRecordDto;
import ir.negahdar.heli.model.asset.LogbookEntryDto;
import ir.negahdar.heli.model.asset.UnitItemImportResult;
import ir.negahdar.heli.service.asset.AssetService;
import jakarta.validation.Valid;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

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

    @PutMapping("/{id}")
    public AssetDto update(@PathVariable Long id, @Valid @RequestBody AssetUpdateRequest request) {
        return assetService.update(id, request);
    }

    /**
     * Import unit items from an .xlsx file (multipart field "file").
     * Returns the import result: imported count plus one entry per failed
     * row (Excel row number + reason). Duplicates (code/serial already in
     * use) are error rows, not a failed import. Only .xlsx is accepted.
     */
    @PostMapping("/import")
    public UnitItemImportResult importFromExcel(@RequestParam("file") MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Uploaded file is empty.");
        }
        String name = file.getOriginalFilename();
        if (name == null || !name.toLowerCase(Locale.ROOT).endsWith(".xlsx")) {
            throw new IllegalArgumentException("Only .xlsx files are accepted.");
        }
        try {
            return assetService.importFromExcel(file.getInputStream());
        } catch (IOException e) {
            throw new IllegalArgumentException("Failed to read uploaded file.");
        }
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
