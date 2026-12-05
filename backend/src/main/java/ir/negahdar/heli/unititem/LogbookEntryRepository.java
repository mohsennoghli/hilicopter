package ir.negahdar.heli.unititem;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LogbookEntryRepository extends JpaRepository<LogbookEntry, Long> {

    List<LogbookEntry> findByHelicopterIdOrderByEntryDateDesc(Long helicopterId);
}
