package ir.negahdar.heli.controller;

import ir.negahdar.heli.dto.HelicopterDetailDto;
import ir.negahdar.heli.dto.HelicopterDto;
import ir.negahdar.heli.dto.HistoricalRecordDto;
import ir.negahdar.heli.dto.LogbookEntryDto;
import ir.negahdar.heli.service.HelicopterService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/unit-items")
public class UnitItemController {

    private final HelicopterService helicopterService;

    public UnitItemController(HelicopterService helicopterService) {
        this.helicopterService = helicopterService;
    }

    @GetMapping
    public List<HelicopterDto> list() {
        return helicopterService.listAll();
    }

    @GetMapping("/search")
    public List<HelicopterDto> search(@RequestParam("q") String q) {
        return helicopterService.search(q);
    }

    @GetMapping("/{id}")
    public HelicopterDetailDto getById(@PathVariable Long id) {
        return helicopterService.getDetailById(id);
    }

    @GetMapping("/{id}/logbook")
    public List<LogbookEntryDto> logbook(@PathVariable Long id) {
        return helicopterService.logbook(id);
    }

    @GetMapping("/{id}/history")
    public List<HistoricalRecordDto> history(@PathVariable Long id) {
        return helicopterService.history(id);
    }
}
