package ir.negahdar.heli.program.model;

import ir.negahdar.heli.asset.model.Asset;
import ir.negahdar.heli.asset.model.Engine;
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
import ir.negahdar.heli.reference.model.Reference;

@Entity
@Table(name = "inspections")
public class Inspection {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "asset_id", nullable = true)
    private Asset asset;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "interval_hours")
    private BigDecimal intervalHours;

    @Column(name = "interval_days")
    private Integer intervalDays;

    @Column(name = "last_done_date")
    private LocalDate lastDoneDate;

    @Column(name = "next_due_date")
    private LocalDate nextDueDate;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = true)
    private InspectionStatus status;

    @Column(nullable = false, name = "created_at")
    private LocalDateTime createdAt;

    /** Reference document this inspection comes from (CH-01), if any. */
    @ManyToOne
    @JoinColumn(name = "reference_code", referencedColumnName = "reference_code")
    private Reference reference;

    /** Frequency in weeks — hours OR days/weeks/months/years, whichever comes first. */
    @Column(name = "frequency_week")
    private Integer frequencyWeek;

    /** Frequency in months. */
    @Column(name = "frequency_month")
    private Integer frequencyMonth;

    /** Frequency in years. */
    @Column(name = "frequency_year")
    private Integer frequencyYear;

    /** Next due in flight hours. */
    @Column(name = "next_due_hours")
    private BigDecimal nextDueHours;

    /** Next due in landings. */
    @Column(name = "next_due_landing")
    private Integer nextDueLanding;

    /** Engine serial this inspection belongs to, for engine inspections. */
    @Column(name = "engine_serial", length = 100)
    private String engineSerial;

    /** Inspection item this entry was created from (CH-01), if any. */
    @ManyToOne
    @JoinColumn(name = "item_inspection_code")
    private InspectionItem inspectionItem;

    /**
     * Authorization (order) reference for a due-time change of an
     * inspection whose due has passed (CH-05/CC-04). Set only when such
     * a change happens; free text until milestone 2 authentication.
     */
    @Column(name = "due_change_authorization", length = 100)
    private String dueChangeAuthorization;

    /** Date the due time was changed under authorization. */
    @Column(name = "due_change_date")
    private LocalDate dueChangeDate;

    /** Who changed the due time under authorization (free text for now). */
    @Column(name = "due_changed_by", length = 100)
    private String dueChangedBy;

    /**
     * Visit type (CH-11, decision 4): PMI / PMP / OCM / OTHER. Drives the
     * due-recomputation rule of the complete endpoint; null reads as OTHER.
     */
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "visit_type")
    private VisitType visitType;

    /**
     * The parent PMP interval (hours) of a PMI item — informational only.
     * The PMI's own interval_hours drives its next due, not this field.
     */
    @Column(name = "pmp_interval_hours")
    private BigDecimal pmpIntervalHours;

    /** Hours the inspection was last done at (set by the complete endpoint). */
    @Column(name = "last_done_hours")
    private BigDecimal lastDoneHours;

    public Inspection() {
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

    public BigDecimal getIntervalHours() {
        return intervalHours;
    }

    public void setIntervalHours(BigDecimal intervalHours) {
        this.intervalHours = intervalHours;
    }

    public Integer getIntervalDays() {
        return intervalDays;
    }

    public void setIntervalDays(Integer intervalDays) {
        this.intervalDays = intervalDays;
    }

    public LocalDate getLastDoneDate() {
        return lastDoneDate;
    }

    public void setLastDoneDate(LocalDate lastDoneDate) {
        this.lastDoneDate = lastDoneDate;
    }

    public LocalDate getNextDueDate() {
        return nextDueDate;
    }

    public void setNextDueDate(LocalDate nextDueDate) {
        this.nextDueDate = nextDueDate;
    }

    public InspectionStatus getStatus() {
        return status;
    }

    public void setStatus(InspectionStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Reference getReference() {
        return reference;
    }

    public void setReference(Reference reference) {
        this.reference = reference;
    }

    public Integer getFrequencyWeek() {
        return frequencyWeek;
    }

    public void setFrequencyWeek(Integer frequencyWeek) {
        this.frequencyWeek = frequencyWeek;
    }

    public Integer getFrequencyMonth() {
        return frequencyMonth;
    }

    public void setFrequencyMonth(Integer frequencyMonth) {
        this.frequencyMonth = frequencyMonth;
    }

    public Integer getFrequencyYear() {
        return frequencyYear;
    }

    public void setFrequencyYear(Integer frequencyYear) {
        this.frequencyYear = frequencyYear;
    }

    public BigDecimal getNextDueHours() {
        return nextDueHours;
    }

    public void setNextDueHours(BigDecimal nextDueHours) {
        this.nextDueHours = nextDueHours;
    }

    public Integer getNextDueLanding() {
        return nextDueLanding;
    }

    public void setNextDueLanding(Integer nextDueLanding) {
        this.nextDueLanding = nextDueLanding;
    }

    public String getEngineSerial() {
        return engineSerial;
    }

    public void setEngineSerial(String engineSerial) {
        this.engineSerial = engineSerial;
    }

    public InspectionItem getInspectionItem() {
        return inspectionItem;
    }

    public void setInspectionItem(InspectionItem inspectionItem) {
        this.inspectionItem = inspectionItem;
    }

    public String getDueChangeAuthorization() {
        return dueChangeAuthorization;
    }

    public void setDueChangeAuthorization(String dueChangeAuthorization) {
        this.dueChangeAuthorization = dueChangeAuthorization;
    }

    public LocalDate getDueChangeDate() {
        return dueChangeDate;
    }

    public void setDueChangeDate(LocalDate dueChangeDate) {
        this.dueChangeDate = dueChangeDate;
    }

    public String getDueChangedBy() {
        return dueChangedBy;
    }

    public void setDueChangedBy(String dueChangedBy) {
        this.dueChangedBy = dueChangedBy;
    }

    public VisitType getVisitType() {
        return visitType;
    }

    public void setVisitType(VisitType visitType) {
        this.visitType = visitType;
    }

    public BigDecimal getPmpIntervalHours() {
        return pmpIntervalHours;
    }

    public void setPmpIntervalHours(BigDecimal pmpIntervalHours) {
        this.pmpIntervalHours = pmpIntervalHours;
    }

    public BigDecimal getLastDoneHours() {
        return lastDoneHours;
    }

    public void setLastDoneHours(BigDecimal lastDoneHours) {
        this.lastDoneHours = lastDoneHours;
    }

}
