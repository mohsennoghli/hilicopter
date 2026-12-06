package ir.negahdar.heli.unititem.repository;

import ir.negahdar.heli.unititem.model.LogbookEntry;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LogbookEntryRepository extends JpaRepository<LogbookEntry, Long> {

    List<LogbookEntry> findByAssetIdOrderByEntryDateDesc(Long assetId);
}
