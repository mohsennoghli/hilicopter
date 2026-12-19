package ir.negahdar.heli.service.reference;

import ir.negahdar.heli.model.reference.AircraftTypeDto;
import ir.negahdar.heli.model.reference.AircraftTypeRequest;
import java.util.List;

/** Aircraft types with their unique 10-digit Modreska code. */
public interface AircraftTypeService {

    List<AircraftTypeDto> listAircraftTypes();

    AircraftTypeDto createAircraftType(AircraftTypeRequest request);

    AircraftTypeDto updateAircraftType(Long id, AircraftTypeRequest request);

    void deleteAircraftType(Long id);
}
