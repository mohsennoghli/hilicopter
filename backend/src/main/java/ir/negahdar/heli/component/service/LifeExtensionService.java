package ir.negahdar.heli.component.service;

import ir.negahdar.heli.component.model.LifeExtensionDto;
import ir.negahdar.heli.component.model.LifeExtensionRequest;
import ir.negahdar.heli.component.model.LifeExtensionStatusRequest;
import java.util.List;

/** Life extensions for life-limited (TC/RC/CC) components. Only a part with
 *  isLifeLimited=true can be extended; an APPROVED extension moves the part's
 *  own limits to the new values while the record keeps the previous limits
 *  as append-only history.
 *
 * <p>Life extension is NOT a routine unit-level act: it is AMCOM-directive-
 * driven, approved by the AMCOM engineering/airworthiness authority.
 * Approval therefore REQUIRES an authorityReference (AMCOM directive
 * number) and basis ENGINEERING_ORDER. */
public interface LifeExtensionService {

    List<LifeExtensionDto> list(Long partId, Long assetId);

    LifeExtensionDto getById(Long id);

    LifeExtensionDto create(LifeExtensionRequest request);

    /** REQUESTED -> APPROVED (applies the new limits to the part) or REJECTED. */
    LifeExtensionDto updateStatus(Long id, LifeExtensionStatusRequest request);
}
