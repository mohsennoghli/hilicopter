package ir.negahdar.heli.unititem.model;

import ir.negahdar.heli.component.model.Part;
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
@Table(name = "historical_records")
public class HistoricalRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "asset_id", nullable = true)
    private Asset asset;

    @ManyToOne
    @JoinColumn(name = "part_id", nullable = true)
    private Part part;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = true, name = "record_type")
    private HistoricalRecordType recordType;

    @Column(nullable = false, name = "event_date")
    private LocalDate eventDate;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(name = "hours_at_event")
    private BigDecimal hoursAtEvent;

    @Column(name = "cycles_at_event")
    private Integer cyclesAtEvent;

    @Column(length = 200)
    private String reference;

    @Column(nullable = false, name = "created_at")
    private LocalDateTime createdAt;

    public HistoricalRecord() {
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

    public Part getPart() {
        return part;
    }

    public void setPart(Part part) {
        this.part = part;
    }

    public HistoricalRecordType getRecordType() {
        return recordType;
    }

    public void setRecordType(HistoricalRecordType recordType) {
        this.recordType = recordType;
    }

    public LocalDate getEventDate() {
        return eventDate;
    }

    public void setEventDate(LocalDate eventDate) {
        this.eventDate = eventDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getHoursAtEvent() {
        return hoursAtEvent;
    }

    public void setHoursAtEvent(BigDecimal hoursAtEvent) {
        this.hoursAtEvent = hoursAtEvent;
    }

    public Integer getCyclesAtEvent() {
        return cyclesAtEvent;
    }

    public void setCyclesAtEvent(Integer cyclesAtEvent) {
        this.cyclesAtEvent = cyclesAtEvent;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

}
