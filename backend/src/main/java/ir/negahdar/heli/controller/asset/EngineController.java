package ir.negahdar.heli.controller.asset;

import ir.negahdar.heli.model.asset.EngineDto;
import ir.negahdar.heli.service.asset.EngineService;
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
