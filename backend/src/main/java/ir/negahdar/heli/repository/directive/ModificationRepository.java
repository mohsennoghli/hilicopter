package ir.negahdar.heli.repository.directive;

import ir.negahdar.heli.model.directive.Modification;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ModificationRepository extends JpaRepository<Modification, Long> {

    Optional<Modification> findByModificationNumber(String modificationNumber);
    List<Modification> findByAssetId(Long assetId);
}
