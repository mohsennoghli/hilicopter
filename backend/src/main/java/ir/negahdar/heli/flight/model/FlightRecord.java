package ir.negahdar.heli.flight.model;

import ir.negahdar.heli.unititem.model.Asset;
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
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

/**
 * DA Form 2408-12, Aviator and Flight Record (CH-13): one row per flying
 * day of one aircraft — flight time (hours + minutes as entered), landings,
 * auto-rotations and hot starts, the mission unit and station, and the
 * twin-engine fields (CH-15). The day status is OPEN until EndDay
 * (Save_EndDay) transfers the day to form -13 and closes the record.
 */
@Entity
@Table(name = "flight_records")
public class FlightRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "asset_id", nullable = false)
    private Asset asset;

    @Column(nullable = false, name = "flight_date")
    private LocalDate flightDate;

    @Column(length = 50, name = "tail_number")
    private String tailNumber;

    @Column(length = 100, name = "serial_number")
    private String serialNumber;

    @Column(length = 100)
    private String model;

    /**
     * Mission unit (CH-21, decision 5): free text in phase 1. The
     * unit-match precondition is recorded, not enforced, until
     * milestone-2 authentication; see the README.
     */
    @Column(length = 200)
    private String organization;

    @Column(length = 100)
    private String station;

    @Column(nullable = false, name = "flight_hours")
    private Integer flightHours;

    @Column(nullable = false, name = "flight_minutes")
    private Integer flightMinutes;

    @Column(name = "landings")
    private Integer landings;

    @Column(name = "auto_rotations")
    private Integer autoRotations;

    @Column(name = "hot_starts")
    private Integer hotStarts;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = false)
    private FlightRecordStatus status;

    // ---- Twin-engine fields (CH-15) ----
    // Serials and flown hours of each engine, recorded on the flight
    // record. Updating per-engine totals from these hours is deferred to
    // the twin-engine batch (Phase D): there is no engine-hours model yet,
    // so EndDay does NOT touch engine hours.
    @Column(length = 100, name = "engine1_serial")
    private String engine1Serial;

    @Column(length = 100, name = "engine2_serial")
    private String engine2Serial;

    @Column(name = "engine1_hours", precision = 10, scale = 2)
    private BigDecimal engine1Hours;

    @Column(name = "engine2_hours", precision = 10, scale = 2)
    private BigDecimal engine2Hours;

    @Column(nullable = false, name = "created_at")
    private LocalDateTime createdAt;

    public FlightRecord() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Asset getAsset() {
        return asset;
    }

    public void setAsset(Asset asset) {
        this.asset = asset;
    }

    public LocalDate getFlightDate() {
        return flightDate;
    }

    public void setFlightDate(LocalDate flightDate) {
        this.flightDate = flightDate;
    }

    public String getTailNumber() {
        return tailNumber;
    }

    public void setTailNumber(String tailNumber) {
        this.tailNumber = tailNumber;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getOrganization() {
        return organization;
    }

    public void setOrganization(String organization) {
        this.organization = organization;
    }

    public String getStation() {
        return station;
    }

    public void setStation(String station) {
        this.station = station;
    }

    public Integer getFlightHours() {
        return flightHours;
    }

    public void setFlightHours(Integer flightHours) {
        this.flightHours = flightHours;
    }

    public Integer getFlightMinutes() {
        return flightMinutes;
    }

    public void setFlightMinutes(Integer flightMinutes) {
        this.flightMinutes = flightMinutes;
    }

    public Integer getLandings() {
        return landings;
    }

    public void setLandings(Integer landings) {
        this.landings = landings;
    }

    public Integer getAutoRotations() {
        return autoRotations;
    }

    public void setAutoRotations(Integer autoRotations) {
        this.autoRotations = autoRotations;
    }

    public Integer getHotStarts() {
        return hotStarts;
    }

    public void setHotStarts(Integer hotStarts) {
        this.hotStarts = hotStarts;
    }

    public FlightRecordStatus getStatus() {
        return status;
    }

    public void setStatus(FlightRecordStatus status) {
        this.status = status;
    }

    public String getEngine1Serial() {
        return engine1Serial;
    }

    public void setEngine1Serial(String engine1Serial) {
        this.engine1Serial = engine1Serial;
    }

    public String getEngine2Serial() {
        return engine2Serial;
    }

    public void setEngine2Serial(String engine2Serial) {
        this.engine2Serial = engine2Serial;
    }

    public BigDecimal getEngine1Hours() {
        return engine1Hours;
    }

    public void setEngine1Hours(BigDecimal engine1Hours) {
        this.engine1Hours = engine1Hours;
    }

    public BigDecimal getEngine2Hours() {
        return engine2Hours;
    }

    public void setEngine2Hours(BigDecimal engine2Hours) {
        this.engine2Hours = engine2Hours;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

}
