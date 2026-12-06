package ir.negahdar.heli.component.controller;

import ir.negahdar.heli.component.model.CarryForwardDto;
import ir.negahdar.heli.component.service.ComponentService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/carry-forwards")
public class CarryForwardController {

    private final ComponentService componentService;

    public CarryForwardController(ComponentService componentService) {
        this.componentService = componentService;
    }

    @GetMapping
    public List<CarryForwardDto> list(@RequestParam(required = false) Long assetId) {
        return componentService.listCarryForwards(assetId);
    }
}
