package ir.negahdar.heli.model.program;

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
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "activity_cards")
public class ActivityCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50, name = "task_number")
    private String taskNumber;

    @Column(nullable = true, length = 10, name = "ata_chapter")
    private String ataChapter;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(length = 200)
    private String reference;

    @Column(name = "est_man_hours")
    private BigDecimal estManHours;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = true)
    private ActivityCardSource source;

    @Column(nullable = false, name = "created_date")
    private LocalDate createdDate;

    /**
     * Helicopter types the card applies to, comma-separated (e.g.
     * "AH-1J"). TM cards carry their lineage stand-in mapping here.
     */
    @Column(columnDefinition = "TEXT", name = "applicable_types")
    private String applicableTypes;

    /**
     * Aircraft type this card belongs to. Each type has many activity
     * cards; a card belongs to one type.
     */
    @Column(length = 50, name = "aircraft_type")
    private String aircraftType;

    /**
     * Source traceability: document, section, page, item, phase, system,
     * interval, source type, fidelity and lineage note, as one text.
     */
    @Column(columnDefinition = "TEXT", name = "source_ref")
    private String sourceRef;

    public ActivityCard() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTaskNumber() {
        return taskNumber;
    }

    public void setTaskNumber(String taskNumber) {
        this.taskNumber = taskNumber;
    }

    public String getAtaChapter() {
        return ataChapter;
    }

    public void setAtaChapter(String ataChapter) {
        this.ataChapter = ataChapter;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public BigDecimal getEstManHours() {
        return estManHours;
    }

    public void setEstManHours(BigDecimal estManHours) {
        this.estManHours = estManHours;
    }

    public ActivityCardSource getSource() {
        return source;
    }

    public void setSource(ActivityCardSource source) {
        this.source = source;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    public String getApplicableTypes() {
        return applicableTypes;
    }

    public void setApplicableTypes(String applicableTypes) {
        this.applicableTypes = applicableTypes;
    }

    public String getSourceRef() {
        return sourceRef;
    }

    public void setSourceRef(String sourceRef) {
        this.sourceRef = sourceRef;
    }


    public String getAircraftType() { return aircraftType; }
    public void setAircraftType(String aircraftType) { this.aircraftType = aircraftType; }
}
