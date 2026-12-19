package ir.negahdar.heli.service.reference;

import ir.negahdar.heli.model.reference.AircraftTypeDto;
import ir.negahdar.heli.model.reference.AircraftTypeRequest;
import java.util.List;

/**
 * Aircraft types with their unique 10-digit Modreska code, defined once
 * for the whole system. Every other form picks its type from this
 * registry, so a rename or a code change here propagates everywhere.
 */
public interface AircraftTypeService {

    List<AircraftTypeDto> listAircraftTypes();

    AircraftTypeDto createAircraftType(AircraftTypeRequest request);

    AircraftTypeDto updateAircraftType(Long id, AircraftTypeRequest request);

    void deleteAircraftType(Long id);

    /**
     * The canonical registry name for a type picked in another form
     * (new helicopter, activity card). A type that is not defined in
     * the registry is rejected with a conflict, so no form can invent
     * a type outside the central definition.
     */
    String requireRegisteredTypeName(String typeName);

    /**
     * Twin-engine test for a type name: the registry engine count
     * decides (2 or more means twin-engine); when the type is not in
     * the registry or has no engine count, the built-in twin-engine
     * list of the 14 fleet types is the fallback.
     */
    boolean isTwinEngineType(String typeName);
}
