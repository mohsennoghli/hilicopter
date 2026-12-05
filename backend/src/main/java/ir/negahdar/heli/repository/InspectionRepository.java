package ir.negahdar.heli.repository;

import ir.negahdar.heli.model.Inspection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface InspectionRepository extends JpaRepository<Inspection, Long> {

    List<Inspection> findByHelicopterId(Long helicopterId);
}
