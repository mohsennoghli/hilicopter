package ir.negahdar.heli.unititem.repository;

import ir.negahdar.heli.unititem.model.Assembly;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssemblyRepository extends JpaRepository<Assembly, Long> {

    List<Assembly> findByAssetId(Long assetId);
}
