package ir.negahdar.heli.defect;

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
import ir.negahdar.heli.unititem.Helicopter;
import ir.negahdar.heli.component.Part;
import ir.negahdar.heli.common.StatusSymbol;
import ir.negahdar.heli.workorder.WorkOrder;

@Entity
@Table(name = "defects")
public class Defect {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "helicopter_id", nullable = true)
    private Helicopter helicopter;

    @ManyToOne
    @JoinColumn(name = "part_id", nullable = true)
    private Part part;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, length = 10, name = "ata_chapter")
    private String ataChapter;

    @Enumerated(EnumType.STRING)
    @Column(nullable = true, name = "status_symbol")
    private StatusSymbol statusSymbol;

    @Enumerated(EnumType.STRING)
    @Column(nullable = true)
    private DefectStatus status;

    @Column(length = 100, name = "reported_by")
    private String reportedBy;

    @Column(name = "flight_hours_at_report")
    private BigDecimal flightHoursAtReport;

    @Column(name = "flight_cycles_at_report")
    private Integer flightCyclesAtReport;

    @Column(nullable = false, name = "reported_date")
    private LocalDate reportedDate;

    @ManyToOne
    @JoinColumn(name = "work_order_id", nullable = true)
    private WorkOrder workOrder;

    @Column(nullable = false, name = "created_at")
    private LocalDateTime createdAt;

    public Defect() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Helicopter getHelicopter() {
        return helicopter;
    }

    public void setHelicopter(Helicopter helicopter) {
        this.helicopter = helicopter;
    }

    public Part getPart() {
        return part;
    }

    public void setPart(Part part) {
        this.part = part;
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

    public String getAtaChapter() {
        return ataChapter;
    }

    public void setAtaChapter(String ataChapter) {
        this.ataChapter = ataChapter;
    }

    public StatusSymbol getStatusSymbol() {
        return statusSymbol;
    }

    public void setStatusSymbol(StatusSymbol statusSymbol) {
        this.statusSymbol = statusSymbol;
    }

    public DefectStatus getStatus() {
        return status;
    }

    public void setStatus(DefectStatus status) {
        this.status = status;
    }

    public String getReportedBy() {
        return reportedBy;
    }

    public void setReportedBy(String reportedBy) {
        this.reportedBy = reportedBy;
    }

    public BigDecimal getFlightHoursAtReport() {
        return flightHoursAtReport;
    }

    public void setFlightHoursAtReport(BigDecimal flightHoursAtReport) {
        this.flightHoursAtReport = flightHoursAtReport;
    }

    public Integer getFlightCyclesAtReport() {
        return flightCyclesAtReport;
    }

    public void setFlightCyclesAtReport(Integer flightCyclesAtReport) {
        this.flightCyclesAtReport = flightCyclesAtReport;
    }

    public LocalDate getReportedDate() {
        return reportedDate;
    }

    public void setReportedDate(LocalDate reportedDate) {
        this.reportedDate = reportedDate;
    }

    public WorkOrder getWorkOrder() {
        return workOrder;
    }

    public void setWorkOrder(WorkOrder workOrder) {
        this.workOrder = workOrder;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

}
