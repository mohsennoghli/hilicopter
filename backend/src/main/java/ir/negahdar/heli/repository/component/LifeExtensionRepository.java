package ir.negahdar.heli.repository.component;

import ir.negahdar.heli.model.component.LifeExtension;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LifeExtensionRepository extends JpaRepository<LifeExtension, Long> {

    List<LifeExtension> findByPartId(Long partId);
    List<LifeExtension> findByPartAssemblyAssetId(Long assetId);
}
