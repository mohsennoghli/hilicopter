package ir.negahdar.heli.repository;

import ir.negahdar.heli.model.LogbookEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LogbookEntryRepository extends JpaRepository<LogbookEntry, Long> {

    List<LogbookEntry> findByHelicopterIdOrderByEntryDateDesc(Long helicopterId);
}
