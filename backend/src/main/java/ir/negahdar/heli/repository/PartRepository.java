package ir.negahdar.heli.repository;

import ir.negahdar.heli.model.Part;
import ir.negahdar.heli.model.PartStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PartRepository extends JpaRepository<Part, Long> {

    Optional<Part> findBySerialNumber(String serialNumber);
    List<Part> findByAssemblyId(Long assemblyId);
    List<Part> findByStatus(PartStatus status);
}
