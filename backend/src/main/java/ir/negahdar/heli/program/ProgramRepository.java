package ir.negahdar.heli.program;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProgramRepository extends JpaRepository<Program, Long> {

    List<Program> findByAssetId(Long assetId);
    List<Program> findByAssetIdAndStatus(Long assetId, ProgramStatus status);
    Optional<Program> findByAssetIdAndActivityCardId(Long assetId, Long activityCardId);
}
