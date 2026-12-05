package ir.negahdar.heli.defect;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DeferredFaultRepository extends JpaRepository<DeferredFault, Long> {

    List<DeferredFault> findByDefectId(Long defectId);
}
