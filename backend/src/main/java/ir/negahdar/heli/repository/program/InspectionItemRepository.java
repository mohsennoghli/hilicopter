package ir.negahdar.heli.repository.program;

import ir.negahdar.heli.model.program.InspectionItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InspectionItemRepository extends JpaRepository<InspectionItem, Long> {

    /** How many inspection items use the reference with this code. */
    long countByReferenceReferenceCode(String referenceCode);
}
