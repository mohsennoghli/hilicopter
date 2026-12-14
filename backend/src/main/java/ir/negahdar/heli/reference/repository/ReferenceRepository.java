package ir.negahdar.heli.reference.repository;

import ir.negahdar.heli.reference.model.Reference;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReferenceRepository extends JpaRepository<Reference, Long> {

    Optional<Reference> findByReferenceCode(String referenceCode);
}
