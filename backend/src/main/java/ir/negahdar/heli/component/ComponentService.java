package ir.negahdar.heli.component;

import java.util.List;

/** Component (serialized / life-limited part) lookups for other modules. */
public interface ComponentService {

    Part findPartById(Long id);

    /** All parts; only life-limited ones when lifeLimited is true. */
    List<PartDto> listParts(Boolean lifeLimited);

    /** Cannibalizations where the asset is the donor or the receiver; all rows when assetId is null. */
    List<CannibalizationDto> listCannibalizations(Long assetId);

    /** Open faults carried forward for the asset; all rows when assetId is null. */
    List<CarryForwardDto> listCarryForwards(Long assetId);
}
