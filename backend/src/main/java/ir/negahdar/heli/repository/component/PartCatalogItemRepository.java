package ir.negahdar.heli.repository.component;

import ir.negahdar.heli.model.component.PartCatalogItem;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PartCatalogItemRepository extends JpaRepository<PartCatalogItem, Long> {

    List<PartCatalogItem> findByAircraftTypeCodeOrderByPartNumberAsc(String aircraftTypeCode);

    List<PartCatalogItem> findAllByOrderByAircraftTypeCodeAscPartNumberAsc();

    Optional<PartCatalogItem> findByAircraftTypeCodeAndPartNumber(
            String aircraftTypeCode, String partNumber);

    boolean existsByAircraftTypeCode(String aircraftTypeCode);
}
