package ir.negahdar.heli.repository;

import ir.negahdar.heli.model.Helicopter;
import ir.negahdar.heli.model.HelicopterStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface HelicopterRepository extends JpaRepository<Helicopter, Long> {

    Optional<Helicopter> findByCode(String code);
    Optional<Helicopter> findBySerialNumber(String serialNumber);
    List<Helicopter> findByTypeContainingIgnoreCase(String type);
    List<Helicopter> findByStatus(HelicopterStatus status);
}
