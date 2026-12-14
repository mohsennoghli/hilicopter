package ir.negahdar.heli.repository.component;

import ir.negahdar.heli.model.component.Cannibalization;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CannibalizationRepository extends JpaRepository<Cannibalization, Long> {

    Optional<Cannibalization> findByCannibalizationNumber(String cannibalizationNumber);
    List<Cannibalization> findByReceivingAssetId(Long assetId);
    List<Cannibalization> findByDonorAssetId(Long assetId);
}
