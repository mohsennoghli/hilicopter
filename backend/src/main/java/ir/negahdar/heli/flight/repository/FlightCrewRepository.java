package ir.negahdar.heli.flight.repository;

import ir.negahdar.heli.flight.model.FlightCrew;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FlightCrewRepository extends JpaRepository<FlightCrew, Long> {

    List<FlightCrew> findByFlightRecordId(Long flightRecordId);

    void deleteByFlightRecordId(Long flightRecordId);
}
