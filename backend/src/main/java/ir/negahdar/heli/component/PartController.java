package ir.negahdar.heli.component;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/parts")
public class PartController {

    private final ComponentService componentService;

    public PartController(ComponentService componentService) {
        this.componentService = componentService;
    }

    @GetMapping
    public List<PartDto> list(@RequestParam(required = false) Boolean lifeLimited,
                              @RequestParam(required = false) Long assetId) {
        if (assetId != null) {
            return componentService.listPartsByAsset(assetId);
        }
        return componentService.listParts(lifeLimited);
    }
}
