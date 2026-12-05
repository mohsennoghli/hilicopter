package ir.negahdar.heli.component;

import java.util.List;

/** Life extensions for life-limited (TC/RC/CC) components. Only a part with
 *  isLifeLimited=true can be extended; an APPROVED extension moves the part's
 *  own limits to the new values while the record keeps the previous limits
 *  as append-only history. */
public interface LifeExtensionService {

    List<LifeExtensionDto> list(Long partId);

    LifeExtensionDto getById(Long id);

    LifeExtensionDto create(LifeExtensionRequest request);

    /** REQUESTED -> APPROVED (applies the new limits to the part) or REJECTED. */
    LifeExtensionDto updateStatus(Long id, LifeExtensionStatusRequest request);
}
