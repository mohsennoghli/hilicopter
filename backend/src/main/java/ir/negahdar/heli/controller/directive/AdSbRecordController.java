package ir.negahdar.heli.controller.directive;

import ir.negahdar.heli.model.directive.AdSbRecordDto;
import ir.negahdar.heli.model.directive.AdSbRecordRequest;
import ir.negahdar.heli.service.directive.AdSbRecordService;
import jakarta.validation.Valid;
import java.util.List;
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

@RestController
@RequestMapping("/api/directives")
public class AdSbRecordController {

    private final AdSbRecordService adSbRecordService;

    public AdSbRecordController(AdSbRecordService adSbRecordService) {
        this.adSbRecordService = adSbRecordService;
    }

    @GetMapping
    public List<AdSbRecordDto> list(@RequestParam(required = false) Long assetId) {
        return adSbRecordService.list(assetId);
    }

    @GetMapping("/{id}")
    public AdSbRecordDto getById(@PathVariable Long id) {
        return adSbRecordService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AdSbRecordDto create(@Valid @RequestBody AdSbRecordRequest request) {
        return adSbRecordService.create(request);
    }

    @PutMapping("/{id}")
    public AdSbRecordDto update(@PathVariable Long id,
                                @Valid @RequestBody AdSbRecordRequest request) {
        return adSbRecordService.update(id, request);
    }
}
