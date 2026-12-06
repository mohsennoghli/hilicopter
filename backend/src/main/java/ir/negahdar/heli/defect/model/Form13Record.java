package ir.negahdar.heli.defect.model;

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
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

/**
 * DA Form 2408-13 (Aircraft Status Information Record) as a real container:
 * one record holds the defects of one aircraft. A -13 is opened per
 * aircraft and stays open while its defects are being dispositioned; a
 * defect is dispositioned by correction via a work order, by transfer to
 * form -14, or by carry-forward to the next -13. When a defect is carried
 * forward, the next -13 is opened on demand and the new defect (same
 * title/name, no rename) is created there — so an old -13 winds down
 * while the newest one is active, and an asset can transiently have two
 * OPEN -13 records. New defects always attach to the NEWEST open -13.
 */
@Entity
@Table(name = "form_13_records")
public class Form13Record {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "asset_id", nullable = false)
    private Asset asset;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = false)
    private Form13Status status;

    @Column(nullable = false, name = "opened_date")
    private LocalDate openedDate;

    @Column(name = "closed_date")
    private LocalDate closedDate;

    @Column(columnDefinition = "TEXT")
    private String remarks;

    @Column(nullable = false, name = "created_at")
    private LocalDateTime createdAt;

    public Form13Record() {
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

    public Form13Status getStatus() {
        return status;
    }

    public void setStatus(Form13Status status) {
        this.status = status;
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

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
