package ir.negahdar.heli.repository;

import ir.negahdar.heli.model.RecurringDefect;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RecurringDefectRepository extends JpaRepository<RecurringDefect, Long> {

    List<RecurringDefect> findByRecurringTrue();
    List<RecurringDefect> findByHelicopterId(Long helicopterId);
}
