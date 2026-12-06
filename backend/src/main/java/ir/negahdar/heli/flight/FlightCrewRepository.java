package ir.negahdar.heli.flight;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FlightCrewRepository extends JpaRepository<FlightCrew, Long> {

    List<FlightCrew> findByFlightRecordId(Long flightRecordId);

    void deleteByFlightRecordId(Long flightRecordId);
}
