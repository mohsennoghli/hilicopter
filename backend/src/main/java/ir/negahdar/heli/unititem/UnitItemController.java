package ir.negahdar.heli.unititem;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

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
