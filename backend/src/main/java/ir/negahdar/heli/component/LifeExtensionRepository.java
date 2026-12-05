package ir.negahdar.heli.component;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LifeExtensionRepository extends JpaRepository<LifeExtension, Long> {

    List<LifeExtension> findByPartId(Long partId);
    List<LifeExtension> findByPartAssemblyAssetId(Long assetId);
}
