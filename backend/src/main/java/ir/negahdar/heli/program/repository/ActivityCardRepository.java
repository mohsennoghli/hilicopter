package ir.negahdar.heli.program.repository;

import ir.negahdar.heli.program.model.ActivityCard;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ActivityCardRepository extends JpaRepository<ActivityCard, Long> {

    Optional<ActivityCard> findByTaskNumber(String taskNumber);
    List<ActivityCard> findByAtaChapter(String ataChapter);
}
