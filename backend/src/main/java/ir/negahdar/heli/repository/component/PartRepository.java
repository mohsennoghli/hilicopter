package ir.negahdar.heli.repository.component;

import ir.negahdar.heli.model.component.Part;
import ir.negahdar.heli.model.component.PartStatus;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PartRepository extends JpaRepository<Part, Long> {

    Optional<Part> findBySerialNumber(String serialNumber);
    List<Part> findByAssemblyId(Long assemblyId);
    List<Part> findByAssemblyAssetId(Long assetId);
    List<Part> findByStatus(PartStatus status);
    List<Part> findByLifeLimited(Boolean lifeLimited);
}
