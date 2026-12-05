package ir.negahdar.heli.repository;

import ir.negahdar.heli.model.ActivityCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ActivityCardRepository extends JpaRepository<ActivityCard, Long> {

    Optional<ActivityCard> findByTaskNumber(String taskNumber);
    List<ActivityCard> findByAtaChapter(String ataChapter);
}
