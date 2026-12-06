package ir.negahdar.heli.unititem.model;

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

@Entity
@Table(name = "logbook_entries")
public class LogbookEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "asset_id", nullable = true)
    private Asset asset;

    @Column(nullable = false, name = "entry_date")
    private LocalDate entryDate;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = true, name = "entry_type")
    private LogbookEntryType entryType;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(name = "flight_hours")
    private BigDecimal flightHours;

    @Column(name = "flight_cycles")
    private Integer flightCycles;

    @Column(length = 100, name = "crs_reference")
    private String crsReference;

    @Column(length = 100, name = "created_by")
    private String createdBy;

    @Column(nullable = false, name = "created_at")
    private LocalDateTime createdAt;

    public LogbookEntry() {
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

    public LocalDate getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(LocalDate entryDate) {
        this.entryDate = entryDate;
    }

    public LogbookEntryType getEntryType() {
        return entryType;
    }

    public void setEntryType(LogbookEntryType entryType) {
        this.entryType = entryType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getFlightHours() {
        return flightHours;
    }

    public void setFlightHours(BigDecimal flightHours) {
        this.flightHours = flightHours;
    }

    public Integer getFlightCycles() {
        return flightCycles;
    }

    public void setFlightCycles(Integer flightCycles) {
        this.flightCycles = flightCycles;
    }

    public String getCrsReference() {
        return crsReference;
    }

    public void setCrsReference(String crsReference) {
        this.crsReference = crsReference;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

}
