package ir.negahdar.heli.component.repository;

import ir.negahdar.heli.component.model.Assembly;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssemblyRepository extends JpaRepository<Assembly, Long> {

    List<Assembly> findByAssetId(Long assetId);

    Optional<Assembly> findByCode(String code);
}
