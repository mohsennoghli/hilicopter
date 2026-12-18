package ir.negahdar.heli.controller.defect;

import ir.negahdar.heli.model.component.Part;
import ir.negahdar.heli.model.defect.CarryForwardRequest;
import ir.negahdar.heli.model.defect.CorrectRequest;
import ir.negahdar.heli.model.defect.DefectDetailDto;
import ir.negahdar.heli.model.defect.DefectDto;
import ir.negahdar.heli.model.defect.DefectRequest;
import ir.negahdar.heli.model.defect.DefectStatus;
import ir.negahdar.heli.model.defect.DefectSymbolHistoryDto;
import ir.negahdar.heli.model.defect.DeferRequest;
import ir.negahdar.heli.model.defect.DeferredFaultDto;
import ir.negahdar.heli.model.defect.MostSeriousDto;
import ir.negahdar.heli.model.defect.RecurringDefectDto;
import ir.negahdar.heli.model.defect.RelatedActionDto;
import ir.negahdar.heli.model.defect.RelatedActionRequest;
import ir.negahdar.heli.model.defect.SymbolAssignmentRequest;
import ir.negahdar.heli.model.defect.TiFindingDto;
import ir.negahdar.heli.model.defect.TiFindingRequest;
import ir.negahdar.heli.service.defect.DefectService;
import ir.negahdar.heli.model.workorder.WorkOrderDto;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/defects")
public class DefectController {

    private final DefectService defectService;

    public DefectController(DefectService defectService) {
        this.defectService = defectService;
    }

    @GetMapping
    public List<DefectDto> list(@RequestParam(required = false) Long assetId,
                                @RequestParam(required = false) DefectStatus status) {
        return defectService.list(assetId, status);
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

    /** DA Form 2408-13 System Status: the most serious open symbol for one asset. */
    @GetMapping("/most-serious")
    public MostSeriousDto mostSerious(@RequestParam Long assetId) {
        return defectService.mostSeriousOpen(assetId);
    }

    @GetMapping("/{id}")
    public DefectDetailDto getById(@PathVariable Long id) {
        return defectService.getById(id);
    }

    @GetMapping("/{id}/related-actions")
    public List<RelatedActionDto> relatedActions(@PathVariable Long id) {
        return defectService.listRelatedActions(id);
    }

    @PostMapping("/{id}/related-actions")
    @ResponseStatus(HttpStatus.CREATED)
    public RelatedActionDto addRelatedAction(@PathVariable Long id,
                                             @Valid @RequestBody RelatedActionRequest request) {
        return defectService.addRelatedAction(id, request);
    }

    @GetMapping("/{id}/ti-findings")
    public List<TiFindingDto> tiFindings(@PathVariable Long id) {
        return defectService.listTiFindings(id);
    }

    @PostMapping("/{id}/ti-findings")
    @ResponseStatus(HttpStatus.CREATED)
    public TiFindingDto addTiFinding(@PathVariable Long id,
                                     @Valid @RequestBody TiFindingRequest request) {
        return defectService.addTiFinding(id, request);
    }

    @GetMapping("/{id}/deferrals")
    public List<DeferredFaultDto> deferrals(@PathVariable Long id) {
        return defectService.listDeferrals(id);
    }

    /** All -14-1 deferral records of one aircraft (print sheet CH-40). */
    @GetMapping("/deferred-faults")
    public List<DeferredFaultDto> deferredFaultsByAsset(@RequestParam Long assetId) {
        return defectService.listDeferredFaultsByAsset(assetId);
    }

    /** Fix-or-defer gate, step 1: correct the fault (Part II of the -13-1 block). */
    @PostMapping("/{id}/correct")
    public DefectDto correct(@PathVariable Long id,
                             @Valid @RequestBody CorrectRequest request) {
        return defectService.correctDefect(id, request);
    }

    /** Fix-or-defer gate, step 2: defer the fault to DA Form 2408-14-1 (CH-25/CH-26/CH-30). */
    @PostMapping("/{id}/defer")
    @ResponseStatus(HttpStatus.CREATED)
    public DeferredFaultDto defer(@PathVariable Long id,
                                  @Valid @RequestBody DeferRequest request) {
        return defectService.deferDefect(id, request);
    }

    /** Phase D (CH-23): TI symbol assignment — assign/change the fault's status symbol. */
    @PatchMapping("/{id}/symbol")
    public DefectDto assignSymbol(@PathVariable Long id,
                                  @Valid @RequestBody SymbolAssignmentRequest request) {
        return defectService.assignSymbol(id, request);
    }

    /** Form 13 stage 1: symbol-change history (timeline) of one fault. */
    @GetMapping("/{id}/symbol-history")
    public List<DefectSymbolHistoryDto> symbolHistory(@PathVariable Long id) {
        return defectService.listSymbolHistory(id);
    }

    /** Phase D (CH-24): convert the fault into a work order (DRAFT, auto-numbered WO-XXXX). */
    @PostMapping("/{id}/create-work-order")
    @ResponseStatus(HttpStatus.CREATED)
    public WorkOrderDto createWorkOrder(@PathVariable Long id) {
        return defectService.createWorkOrderForDefect(id);
    }

    /** Fix-or-defer gate, step 3: carry the fault forward (explicit "CF" closeout). */
    @PostMapping("/{id}/carry-forward")
    public DefectDto carryForward(@PathVariable Long id,
                                  @RequestBody(required = false) CarryForwardRequest request) {
        return defectService.carryForwardDefect(id, request);
    }

    /** Re-enter a deferred fault on the current -13-1 by its re-enter date. */
    @PostMapping("/deferred-faults/{deferredFaultId}/re-enter")
    public DefectDto reEnterDeferred(@PathVariable Long deferredFaultId) {
        return defectService.reEnterDeferredFault(deferredFaultId);
    }
}
