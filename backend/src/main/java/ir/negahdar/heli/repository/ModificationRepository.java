package ir.negahdar.heli.repository;

import ir.negahdar.heli.model.Modification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ModificationRepository extends JpaRepository<Modification, Long> {

    Optional<Modification> findByModificationNumber(String modificationNumber);
    List<Modification> findByHelicopterId(Long helicopterId);
}
