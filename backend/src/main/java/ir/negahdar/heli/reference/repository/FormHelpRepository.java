package ir.negahdar.heli.reference.repository;

import ir.negahdar.heli.reference.model.FormHelp;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FormHelpRepository extends JpaRepository<FormHelp, Long> {

    Optional<FormHelp> findByFormCode(String formCode);

    List<FormHelp> findAllByOrderByFormCodeAsc();
}
