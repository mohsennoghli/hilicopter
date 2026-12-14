package ir.negahdar.heli.workorder.model;

import ir.negahdar.heli.asset.model.Asset;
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
import ir.negahdar.heli.program.model.Program;

@Entity
@Table(name = "work_orders")
public class WorkOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50, name = "wo_number")
    private String woNumber;

    @ManyToOne
    @JoinColumn(name = "asset_id", nullable = true)
    private Asset asset;

    /**
     * The -16 program this order was generated from (V21, automatic
     * work-order generation). Null for orders created from a defect,
     * by hand, or before V21. The duplicate check is built on this
     * link: one OPEN order per program.
     */
    @ManyToOne
    @JoinColumn(name = "program_id", nullable = true)
    private Program program;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = true)
    private WorkOrderType type;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = true)
    private WorkOrderPriority priority;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = true)
    private WorkOrderStatus status;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = true)
    private WorkOrderSource source;

    @Column(length = 100)
    private String station;

    @Column(name = "planned_start")
    private LocalDateTime plannedStart;

    @Column(name = "planned_finish")
    private LocalDateTime plannedFinish;

    @Column(name = "est_hours")
    private BigDecimal estHours;

    @Column(name = "actual_hours")
    private BigDecimal actualHours;

    @Column(nullable = false, name = "opened_date")
    private LocalDate openedDate;

    @Column(name = "closed_date")
    private LocalDate closedDate;

    @Column(length = 100, name = "crs_by")
    private String crsBy;

    @Column(name = "crs_date")
    private LocalDateTime crsDate;

    /**
     * Phase D (CH-24): free-text shop a DRAFT work order is sent to.
     * Phase 1 has no separate shop entity — "send to shop" just records
     * this value and moves the order DRAFT -> OPEN.
     */
    @Column(length = 200, name = "shop")
    private String shop;

    @Column(nullable = false, name = "created_at")
    private LocalDateTime createdAt;

    public WorkOrder() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getWoNumber() {
        return woNumber;
    }

    public void setWoNumber(String woNumber) {
        this.woNumber = woNumber;
    }

    public Asset getAsset() {
        return asset;
    }

    public void setAsset(Asset asset) {
        this.asset = asset;
    }

    public Program getProgram() {
        return program;
    }

    public void setProgram(Program program) {
        this.program = program;
    }

    public WorkOrderType getType() {
        return type;
    }

    public void setType(WorkOrderType type) {
        this.type = type;
    }

    public WorkOrderPriority getPriority() {
        return priority;
    }

    public void setPriority(WorkOrderPriority priority) {
        this.priority = priority;
    }

    public WorkOrderStatus getStatus() {
        return status;
    }

    public void setStatus(WorkOrderStatus status) {
        this.status = status;
    }

    public WorkOrderSource getSource() {
        return source;
    }

    public void setSource(WorkOrderSource source) {
        this.source = source;
    }

    public String getStation() {
        return station;
    }

    public void setStation(String station) {
        this.station = station;
    }

    public LocalDateTime getPlannedStart() {
        return plannedStart;
    }

    public void setPlannedStart(LocalDateTime plannedStart) {
        this.plannedStart = plannedStart;
    }

    public LocalDateTime getPlannedFinish() {
        return plannedFinish;
    }

    public void setPlannedFinish(LocalDateTime plannedFinish) {
        this.plannedFinish = plannedFinish;
    }

    public BigDecimal getEstHours() {
        return estHours;
    }

    public void setEstHours(BigDecimal estHours) {
        this.estHours = estHours;
    }

    public BigDecimal getActualHours() {
        return actualHours;
    }

    public void setActualHours(BigDecimal actualHours) {
        this.actualHours = actualHours;
    }

    public LocalDate getOpenedDate() {
        return openedDate;
    }

    public void setOpenedDate(LocalDate openedDate) {
        this.openedDate = openedDate;
    }

    public LocalDate getClosedDate() {
        return closedDate;
    }

    public void setClosedDate(LocalDate closedDate) {
        this.closedDate = closedDate;
    }

    public String getCrsBy() {
        return crsBy;
    }

    public void setCrsBy(String crsBy) {
        this.crsBy = crsBy;
    }

    public LocalDateTime getCrsDate() {
        return crsDate;
    }

    public void setCrsDate(LocalDateTime crsDate) {
        this.crsDate = crsDate;
    }

    public String getShop() {
        return shop;
    }

    public void setShop(String shop) {
        this.shop = shop;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

}
