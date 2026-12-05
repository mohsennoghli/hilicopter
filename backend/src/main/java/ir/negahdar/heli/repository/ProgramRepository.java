package ir.negahdar.heli.repository;

import ir.negahdar.heli.model.Program;
import ir.negahdar.heli.model.ProgramStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProgramRepository extends JpaRepository<Program, Long> {

    List<Program> findByHelicopterId(Long helicopterId);
    List<Program> findByHelicopterIdAndStatus(Long helicopterId, ProgramStatus status);
}
