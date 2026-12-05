package ir.negahdar.heli.controller;

import ir.negahdar.heli.dto.DefectDto;
import ir.negahdar.heli.dto.DefectRequest;
import ir.negahdar.heli.dto.RecurringDefectDto;
import ir.negahdar.heli.model.DefectStatus;
import ir.negahdar.heli.service.DefectService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/defects")
public class DefectController {

    private final DefectService defectService;

    public DefectController(DefectService defectService) {
        this.defectService = defectService;
    }

    @GetMapping
    public List<DefectDto> list(@RequestParam(required = false) Long helicopterId,
                                @RequestParam(required = false) DefectStatus status) {
        return defectService.list(helicopterId, status);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DefectDto create(@Valid @RequestBody DefectRequest request) {
        return defectService.create(request);
    }

    @GetMapping("/recurring")
    public List<RecurringDefectDto> recurring() {
        return defectService.listRecurring();
    }
}
