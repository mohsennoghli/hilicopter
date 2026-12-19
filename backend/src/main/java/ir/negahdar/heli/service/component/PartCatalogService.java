package ir.negahdar.heli.service.component;

import ir.negahdar.heli.model.component.PartCatalogItemDto;
import ir.negahdar.heli.model.component.PartCatalogItemRequest;
import java.util.List;

/** Parts bank: catalog parts defined per aircraft type. */
public interface PartCatalogService {

    /** Filter by Modreska code and/or type name; both null lists all. */
    List<PartCatalogItemDto> listPartCatalog(String typeCode, String typeName);

    PartCatalogItemDto createPartCatalogItem(PartCatalogItemRequest request);

    PartCatalogItemDto updatePartCatalogItem(Long id, PartCatalogItemRequest request);

    void deletePartCatalogItem(Long id);
}
