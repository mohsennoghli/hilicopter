package ir.negahdar.heli.program.repository;

import ir.negahdar.heli.program.model.InspectionItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InspectionItemRepository extends JpaRepository<InspectionItem, Long> {

    /** How many inspection items use the reference with this code. */
    long countByReferenceReferenceCode(String referenceCode);
}
