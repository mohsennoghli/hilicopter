package ir.negahdar.heli.defect.controller;

import ir.negahdar.heli.defect.model.DefectDto;
import ir.negahdar.heli.defect.model.DefectRequest;
import ir.negahdar.heli.defect.model.Form13RecordDto;
import ir.negahdar.heli.defect.model.Form13Request;
import ir.negahdar.heli.defect.model.Form13Status;
import ir.negahdar.heli.defect.service.Form13Service;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * DA Form 2408-13 records: the container holding the defects of one
 * aircraft. A -13 closes only when every defect on it is dispositioned
 * (corrected via work order, transferred to -14, or carried forward to
 * the next -13); close moves no defect.
 */
@RestController
@RequestMapping("/api/form-13")
public class Form13Controller {

    private final Form13Service form13Service;

    public Form13Controller(Form13Service form13Service) {
        this.form13Service = form13Service;
    }

    /**
     * Form -13 records for the global grid and the per-asset detail view.
     * With assetId: all OPEN -13 records of that asset, newest first
     * (empty when none is open) — the detail page's call, unchanged.
     * Without assetId: ALL -13 records, newest first, optionally filtered
     * by status (OPEN/CLOSED) — the global grid's call.
     */
    @GetMapping
    public List<Form13RecordDto> list(@RequestParam(required = false) Long assetId,
                                      @RequestParam(required = false) Form13Status status) {
        if (assetId != null) {
            return form13Service.listOpenByAsset(assetId);
        }
        return form13Service.listAll(status);
    }

    @GetMapping("/{id}")
    public Form13RecordDto getById(@PathVariable Long id) {
        return form13Service.getById(id);
    }

    /** Manually open a -13; 409 when the asset already has an open one. */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Form13RecordDto open(@Valid @RequestBody Form13Request request) {
        return form13Service.openNew(request.assetId(), request.remarks());
    }

    /** Create several defects on one -13 in one call. */
    @PostMapping("/{id}/defects")
    @ResponseStatus(HttpStatus.CREATED)
    public List<DefectDto> addDefects(@PathVariable Long id,
                                      @Valid @RequestBody List<DefectRequest> requests) {
        return form13Service.addDefects(id, requests);
    }

    /** Close a -13 (only when every defect on it is dispositioned); returns the closed record. */
    @PostMapping("/{id}/close")
    public Form13RecordDto close(@PathVariable Long id) {
        return form13Service.close(id);
    }
}
