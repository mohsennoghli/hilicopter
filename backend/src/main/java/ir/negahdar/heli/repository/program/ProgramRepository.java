package ir.negahdar.heli.repository.program;

import ir.negahdar.heli.model.program.Program;
import ir.negahdar.heli.model.program.ProgramStatus;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProgramRepository extends JpaRepository<Program, Long> {

    List<Program> findByAssetId(Long assetId);
    List<Program> findByAssetIdAndStatus(Long assetId, ProgramStatus status);
    Optional<Program> findByAssetIdAndActivityCardId(Long assetId, Long activityCardId);

    long countByStatus(ProgramStatus status);
    List<Program> findByStatus(ProgramStatus status);
}
