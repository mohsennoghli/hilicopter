package ir.negahdar.heli.service.component;

import ir.negahdar.heli.model.component.CannibalizationDto;
import ir.negahdar.heli.model.component.CannibalizationRequest;
import ir.negahdar.heli.model.component.CannibalizationStatusRequest;
import ir.negahdar.heli.model.defect.CarryForwardDto;
import ir.negahdar.heli.model.defect.CarryForwardStatus;
import ir.negahdar.heli.model.component.Part;
import ir.negahdar.heli.model.component.PartDto;
import ir.negahdar.heli.model.component.PartRequest;
import ir.negahdar.heli.model.defect.Defect;
import java.time.LocalDate;
import java.util.List;
import ir.negahdar.heli.exception.common.InvalidStateException;

/** Component (serialized / life-limited part) lookups for other modules. */
public interface ComponentService {

    Part findPartById(Long id);

    /** Register a serialized sub-assembly part (serial number must be unique). */
    PartDto createPart(PartRequest request);

    /** All parts; only life-limited ones when lifeLimited is true. */
    List<PartDto> listParts(Boolean lifeLimited);

    /** Parts installed on one asset (via their assembly), for life-remaining warnings. */
    List<PartDto> listPartsByAsset(Long assetId);

    /** Cannibalizations where the asset is the donor or the receiver; all rows when assetId is null. */
    List<CannibalizationDto> listCannibalizations(Long assetId);

    /**
     * Record a cannibalization: a serviceable part is taken from a donor aircraft
     * for a receiving aircraft. The part must currently belong to the donor
     * (via its assembly); the number is auto-generated (CANN-NNNN) when omitted.
     * Recording alone does not move the part — it moves only when the
     * cannibalization reaches INSTALLED (see updateCannibalizationStatus).
     */
    CannibalizationDto createCannibalization(CannibalizationRequest request);

    /**
     * Move a cannibalization to its next status.
     * Allowed transitions: REQUESTED -&gt; AUTHORIZED or CANCELLED,
     * AUTHORIZED -&gt; REMOVED or CANCELLED, REMOVED -&gt; INSTALLED,
     * INSTALLED -&gt; COMPLETED. Anything else is rejected with
     * InvalidStateException (409). REMOVED takes the part off the donor
     * (assembly cleared, status SERVICEABLE) and records a REMOVAL history
     * entry on the donor; INSTALLED moves the part onto the receiving
     * aircraft's matching assembly and records an INSTALLATION history
     * entry on the receiver.
     */
    CannibalizationDto updateCannibalizationStatus(Long id, CannibalizationStatusRequest request);

    /** Open faults carried forward for the asset; all rows when assetId is null. */
    List<CarryForwardDto> listCarryForwards(Long assetId);

    /**
     * Record the explicit "CF" carry-forward of a fault (DA Form 2408-13):
     * the old fault is closed and its data is re-entered as a new -13-1
     * fault; this row is the paper trail of that closeout.
     */
    CarryForwardDto recordCarryForward(Defect defect, String reason,
                                       LocalDate carriedFromDate, CarryForwardStatus status);
}
