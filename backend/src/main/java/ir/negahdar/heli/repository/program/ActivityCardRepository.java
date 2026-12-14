package ir.negahdar.heli.repository.program;

import ir.negahdar.heli.model.program.ActivityCard;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ActivityCardRepository extends JpaRepository<ActivityCard, Long> {

    Optional<ActivityCard> findByTaskNumber(String taskNumber);
    List<ActivityCard> findByAtaChapter(String ataChapter);
}
