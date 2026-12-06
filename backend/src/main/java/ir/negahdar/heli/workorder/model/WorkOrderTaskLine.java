package ir.negahdar.heli.workorder.model;

import ir.negahdar.heli.program.model.ActivityCard;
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
@Table(name = "work_order_task_lines")
public class WorkOrderTaskLine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "work_order_id", nullable = true)
    private WorkOrder workOrder;

    @ManyToOne
    @JoinColumn(name = "activity_card_id", nullable = true)
    private ActivityCard activityCard;

    @Column(nullable = false)
    private Integer sequence;

    @Column(length = 50, name = "task_number")
    private String taskNumber;

    @Column(length = 10, name = "ata_chapter")
    private String ataChapter;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(length = 200)
    private String reference;

    @Column(name = "est_man_hours")
    private BigDecimal estManHours;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = true)
    private TaskLineStatus status;

    @Column(nullable = false, name = "created_at")
    private LocalDateTime createdAt;

    public WorkOrderTaskLine() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public WorkOrder getWorkOrder() {
        return workOrder;
    }

    public void setWorkOrder(WorkOrder workOrder) {
        this.workOrder = workOrder;
    }

    public ActivityCard getActivityCard() {
        return activityCard;
    }

    public void setActivityCard(ActivityCard activityCard) {
        this.activityCard = activityCard;
    }

    public Integer getSequence() {
        return sequence;
    }

    public void setSequence(Integer sequence) {
        this.sequence = sequence;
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

    public TaskLineStatus getStatus() {
        return status;
    }

    public void setStatus(TaskLineStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

}
