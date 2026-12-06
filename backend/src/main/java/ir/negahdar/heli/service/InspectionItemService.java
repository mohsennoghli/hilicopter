package ir.negahdar.heli.service;

import ir.negahdar.heli.model.Inspection;
import ir.negahdar.heli.model.InspectionItemDto;
import ir.negahdar.heli.model.InspectionItemRequest;
import java.util.List;

/** Inspection item master operations: CRUD, guarded delete. */
public interface InspectionItemService {

    List<InspectionItemDto> listInspectionItems();

    InspectionItemDto createInspectionItem(InspectionItemRequest request);

    InspectionItemDto updateInspectionItem(Long id, InspectionItemRequest request);

    /**
     * Delete an inspection item. Refuses when the item is used by an
     * inspection or an inspection template (CH-37).
     */
    void deleteInspectionItem(Long id);
}
