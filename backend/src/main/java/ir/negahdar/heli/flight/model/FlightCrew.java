package ir.negahdar.heli.flight.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

/** One crew member of one flight record (CH-14). A record has many crew; several PASSENGER rows are allowed. */
@Entity
@Table(name = "flight_crew")
public class FlightCrew {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "flight_record_id", nullable = false)
    private FlightRecord flightRecord;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = false)
    private FlightCrewRole role;

    @Column(nullable = false, length = 200)
    private String name;

    @Column(nullable = false, name = "created_at")
    private LocalDateTime createdAt;

    public FlightCrew() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public FlightRecord getFlightRecord() {
        return flightRecord;
    }

    public void setFlightRecord(FlightRecord flightRecord) {
        this.flightRecord = flightRecord;
    }

    public FlightCrewRole getRole() {
        return role;
    }

    public void setRole(FlightCrewRole role) {
        this.role = role;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

}
