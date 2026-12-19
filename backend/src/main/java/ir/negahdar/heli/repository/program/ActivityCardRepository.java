package ir.negahdar.heli.repository.program;

import ir.negahdar.heli.model.program.ActivityCard;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ActivityCardRepository extends JpaRepository<ActivityCard, Long> {

    Optional<ActivityCard> findByTaskNumber(String taskNumber);
    List<ActivityCard> findByAtaChapter(String ataChapter);

    boolean existsByAircraftType(String aircraftType);

    /** Type rename in the central registry propagates to the cards of the type. */
    @Modifying
    @Query("UPDATE ActivityCard c SET c.aircraftType = :newType WHERE c.aircraftType = :oldType")
    int renameAircraftType(@Param("oldType") String oldType, @Param("newType") String newType);

    /** Cards whose comma-separated applicable-types list may contain the token. */
    List<ActivityCard> findByApplicableTypesContaining(String fragment);
}
