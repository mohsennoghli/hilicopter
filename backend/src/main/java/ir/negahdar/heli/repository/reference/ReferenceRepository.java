package ir.negahdar.heli.repository.reference;

import ir.negahdar.heli.model.reference.Reference;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReferenceRepository extends JpaRepository<Reference, Long> {

    Optional<Reference> findByReferenceCode(String referenceCode);
}
