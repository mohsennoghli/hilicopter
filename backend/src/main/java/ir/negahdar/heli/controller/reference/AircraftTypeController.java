package ir.negahdar.heli.controller.reference;

import ir.negahdar.heli.model.reference.AircraftTypeDto;
import ir.negahdar.heli.model.reference.AircraftTypeRequest;
import ir.negahdar.heli.service.reference.AircraftTypeService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** Aircraft types, each with its unique 10-digit Modreska code. */
@RestController
@RequestMapping("/api/aircraft-types")
public class AircraftTypeController {

    private final AircraftTypeService aircraftTypeService;

    public AircraftTypeController(AircraftTypeService aircraftTypeService) {
        this.aircraftTypeService = aircraftTypeService;
    }

    @GetMapping
    public List<AircraftTypeDto> list() {
        return aircraftTypeService.listAircraftTypes();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AircraftTypeDto create(@Valid @RequestBody AircraftTypeRequest request) {
        return aircraftTypeService.createAircraftType(request);
    }

    @PutMapping("/{id}")
    public AircraftTypeDto update(@PathVariable Long id,
                                  @Valid @RequestBody AircraftTypeRequest request) {
        return aircraftTypeService.updateAircraftType(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        aircraftTypeService.deleteAircraftType(id);
    }
}
