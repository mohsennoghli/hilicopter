package ir.negahdar.heli.repository;

import ir.negahdar.heli.model.Cannibalization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CannibalizationRepository extends JpaRepository<Cannibalization, Long> {

    Optional<Cannibalization> findByCannibalizationNumber(String cannibalizationNumber);
    List<Cannibalization> findByReceivingHelicopterId(Long helicopterId);
    List<Cannibalization> findByDonorHelicopterId(Long helicopterId);
}
