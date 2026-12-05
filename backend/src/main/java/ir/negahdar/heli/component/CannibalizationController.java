package ir.negahdar.heli.component;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/cannibalizations")
public class CannibalizationController {

    private final ComponentService componentService;

    public CannibalizationController(ComponentService componentService) {
        this.componentService = componentService;
    }

    @GetMapping
    public List<CannibalizationDto> list(@RequestParam(required = false) Long assetId) {
        return componentService.listCannibalizations(assetId);
    }
}
