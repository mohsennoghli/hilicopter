package ir.negahdar.heli.program.model;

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

@Entity
@Table(name = "programs")
public class Program {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "asset_id", nullable = true)
    private Asset asset;

    @ManyToOne
    @JoinColumn(name = "activity_card_id", nullable = true)
    private ActivityCard activityCard;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(name = "interval_hours")
    private BigDecimal intervalHours;

    @Column(name = "interval_cycles")
    private Integer intervalCycles;

    @Column(name = "interval_days")
    private Integer intervalDays;

    @Column(name = "last_done_hours")
    private BigDecimal lastDoneHours;

    @Column(name = "last_done_date")
    private LocalDate lastDoneDate;

    @Column(name = "next_due_hours")
    private BigDecimal nextDueHours;

    @Column(name = "next_due_date")
    private LocalDate nextDueDate;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = true)
    private ProgramStatus status;

    /**
     * Visit type (CH-11, decision 4): PMI / PMP / OCM / OTHER. Display
     * only in phase 1 — no recomputation trigger exists for programs yet,
     * so a program's next due never moves by itself.
     */
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "visit_type")
    private VisitType visitType;

    @Column(nullable = false, name = "created_at")
    private LocalDateTime createdAt;

    public Program() {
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

    public ActivityCard getActivityCard() {
        return activityCard;
    }

    public void setActivityCard(ActivityCard activityCard) {
        this.activityCard = activityCard;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public BigDecimal getIntervalHours() {
        return intervalHours;
    }

    public void setIntervalHours(BigDecimal intervalHours) {
        this.intervalHours = intervalHours;
    }

    public Integer getIntervalCycles() {
        return intervalCycles;
    }

    public void setIntervalCycles(Integer intervalCycles) {
        this.intervalCycles = intervalCycles;
    }

    public Integer getIntervalDays() {
        return intervalDays;
    }

    public void setIntervalDays(Integer intervalDays) {
        this.intervalDays = intervalDays;
    }

    public BigDecimal getLastDoneHours() {
        return lastDoneHours;
    }

    public void setLastDoneHours(BigDecimal lastDoneHours) {
        this.lastDoneHours = lastDoneHours;
    }

    public LocalDate getLastDoneDate() {
        return lastDoneDate;
    }

    public void setLastDoneDate(LocalDate lastDoneDate) {
        this.lastDoneDate = lastDoneDate;
    }

    public BigDecimal getNextDueHours() {
        return nextDueHours;
    }

    public void setNextDueHours(BigDecimal nextDueHours) {
        this.nextDueHours = nextDueHours;
    }

    public LocalDate getNextDueDate() {
        return nextDueDate;
    }

    public void setNextDueDate(LocalDate nextDueDate) {
        this.nextDueDate = nextDueDate;
    }

    public ProgramStatus getStatus() {
        return status;
    }

    public void setStatus(ProgramStatus status) {
        this.status = status;
    }

    public VisitType getVisitType() {
        return visitType;
    }

    public void setVisitType(VisitType visitType) {
        this.visitType = visitType;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

}
