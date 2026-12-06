package ir.negahdar.heli.unititem.controller;

import ir.negahdar.heli.unititem.model.EngineDto;
import ir.negahdar.heli.unititem.service.EngineService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/engines")
public class EngineController {

    private final EngineService engineService;

    public EngineController(EngineService engineService) {
        this.engineService = engineService;
    }

    @GetMapping
    public List<EngineDto> list(@RequestParam Long assetId) {
        return engineService.listByAsset(assetId);
    }
}
