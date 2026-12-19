package ir.negahdar.heli.repository.reference;

import ir.negahdar.heli.model.reference.AircraftType;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AircraftTypeRepository extends JpaRepository<AircraftType, Long> {

    Optional<AircraftType> findByCode(String code);

    Optional<AircraftType> findByName(String name);

    List<AircraftType> findAllByOrderByCodeAsc();
}
