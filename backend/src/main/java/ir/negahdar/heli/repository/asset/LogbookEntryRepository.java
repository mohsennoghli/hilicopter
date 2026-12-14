package ir.negahdar.heli.repository.asset;

import ir.negahdar.heli.model.asset.LogbookEntry;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LogbookEntryRepository extends JpaRepository<LogbookEntry, Long> {

    List<LogbookEntry> findByAssetIdOrderByEntryDateDesc(Long assetId);
}
