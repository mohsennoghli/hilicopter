package ir.negahdar.heli.repository.component;

import ir.negahdar.heli.model.component.Assembly;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssemblyRepository extends JpaRepository<Assembly, Long> {

    List<Assembly> findByAssetId(Long assetId);

    Optional<Assembly> findByCode(String code);

    boolean existsByParentAssemblyId(Long parentAssemblyId);
}
