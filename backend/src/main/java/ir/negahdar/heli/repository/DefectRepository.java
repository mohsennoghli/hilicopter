package ir.negahdar.heli.repository;

import ir.negahdar.heli.model.Defect;
import ir.negahdar.heli.model.DefectStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DefectRepository extends JpaRepository<Defect, Long> {

    List<Defect> findByHelicopterId(Long helicopterId);
    List<Defect> findByHelicopterIdAndStatus(Long helicopterId, DefectStatus status);
    List<Defect> findByStatus(DefectStatus status);
    long countByHelicopterIdAndStatus(Long helicopterId, DefectStatus status);
}
