package ir.negahdar.heli.flight.controller;

import ir.negahdar.heli.flight.model.EndDayResult;
import ir.negahdar.heli.flight.model.FlightRecordDto;
import ir.negahdar.heli.flight.model.FlightRecordRequest;
import ir.negahdar.heli.flight.model.FlightRecordUpdateRequest;
import ir.negahdar.heli.flight.service.FlightRecordService;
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

/** DA Form 2408-12, Aviator and Flight Record (Phase C, CH-16). */
@RestController
@RequestMapping("/api/flight-records")
public class FlightRecordController {

    private final FlightRecordService flightRecordService;

    public FlightRecordController(FlightRecordService flightRecordService) {
        this.flightRecordService = flightRecordService;
    }

    @GetMapping
    public List<FlightRecordDto> list(@RequestParam Long assetId) {
        return flightRecordService.listByAsset(assetId);
    }

    @GetMapping("/{id}")
    public FlightRecordDto getById(@PathVariable Long id) {
        return flightRecordService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FlightRecordDto create(@Valid @RequestBody FlightRecordRequest request) {
        return flightRecordService.create(request);
    }

    @PutMapping("/{id}")
    public FlightRecordDto update(@PathVariable Long id,
                                  @Valid @RequestBody FlightRecordUpdateRequest request) {
        return flightRecordService.update(id, request);
    }

    /** Save_EndDay: transfer the day to form -13 and close the record (CH-17). */
    @PostMapping("/{id}/end-day")
    public EndDayResult endDay(@PathVariable Long id) {
        return flightRecordService.endDay(id);
    }
}
