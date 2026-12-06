package ir.negahdar.heli.workorder.model;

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
import java.time.LocalDateTime;

@Entity
@Table(name = "work_order_parts")
public class WorkOrderPart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "work_order_id", nullable = true)
    private WorkOrder workOrder;

    @ManyToOne
    @JoinColumn(name = "part_removed_id", nullable = true)
    private Part partRemoved;

    @ManyToOne
    @JoinColumn(name = "part_installed_id", nullable = true)
    private Part partInstalled;

    @Column(nullable = false, length = 100, name = "part_number")
    private String partNumber;

    @Column(nullable = false)
    private Integer quantity;

    @Column(length = 100, name = "batch_number")
    private String batchNumber;

    @Column(length = 100, name = "release_cert")
    private String releaseCert;

    @Column(nullable = false, name = "created_at")
    private LocalDateTime createdAt;

    public WorkOrderPart() {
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

    public Part getPartRemoved() {
        return partRemoved;
    }

    public void setPartRemoved(Part partRemoved) {
        this.partRemoved = partRemoved;
    }

    public Part getPartInstalled() {
        return partInstalled;
    }

    public void setPartInstalled(Part partInstalled) {
        this.partInstalled = partInstalled;
    }

    public String getPartNumber() {
        return partNumber;
    }

    public void setPartNumber(String partNumber) {
        this.partNumber = partNumber;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getBatchNumber() {
        return batchNumber;
    }

    public void setBatchNumber(String batchNumber) {
        this.batchNumber = batchNumber;
    }

    public String getReleaseCert() {
        return releaseCert;
    }

    public void setReleaseCert(String releaseCert) {
        this.releaseCert = releaseCert;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

}
