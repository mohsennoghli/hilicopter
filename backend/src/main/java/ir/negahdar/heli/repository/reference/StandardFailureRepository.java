package ir.negahdar.heli.repository.reference;

import ir.negahdar.heli.model.reference.StandardFailure;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StandardFailureRepository extends JpaRepository<StandardFailure, Long> {

    Optional<StandardFailure> findByCode(String code);

    List<StandardFailure> findAllByOrderByCodeAsc();

    /** Rows whose comma-separated applicable-types list may contain the token. */
    List<StandardFailure> findByApplicableTypesContaining(String fragment);
}
