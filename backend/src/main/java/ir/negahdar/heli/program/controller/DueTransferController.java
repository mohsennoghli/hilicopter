package ir.negahdar.heli.program.controller;

import ir.negahdar.heli.program.model.DueTransferResult;
import ir.negahdar.heli.program.service.DueTransferService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Due-transfer engine endpoint (Phase B, CH-06/CH-22/CC-01). The engine is
 * also triggered by the frontend when a Unit Item detail page loads and by
 * the EndDay flow of form 12-2408; this endpoint is the manual trigger.
 */
@RestController
@RequestMapping("/api/due-transfer")
public class DueTransferController {

    private final DueTransferService dueTransferService;

    public DueTransferController(DueTransferService dueTransferService) {
        this.dueTransferService = dueTransferService;
    }

    /**
     * Run the due-transfer check for one asset. Returns how many Red X
     * defects were created, split by source: {created, inspections, programs}.
     */
    @PostMapping("/run")
    public DueTransferResult run(@RequestParam Long assetId) {
        return dueTransferService.runForAsset(assetId);
    }
}
