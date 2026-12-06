package ir.negahdar.heli.repository;

import ir.negahdar.heli.model.FlightCrew;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FlightCrewRepository extends JpaRepository<FlightCrew, Long> {

    List<FlightCrew> findByFlightRecordId(Long flightRecordId);

    void deleteByFlightRecordId(Long flightRecordId);
}
