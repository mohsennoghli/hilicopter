package ir.negahdar.heli.repository.reference;

import ir.negahdar.heli.model.reference.Reference;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReferenceRepository extends JpaRepository<Reference, Long> {

    Optional<Reference> findByReferenceCode(String referenceCode);

    /** Documents whose comma-separated covered-types list may contain the token. */
    List<Reference> findByCoveredTypesContaining(String fragment);
}
