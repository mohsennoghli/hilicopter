package ir.negahdar.heli.component.model;

import ir.negahdar.heli.common.StatusSymbol;
import ir.negahdar.heli.defect.model.Defect;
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
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "carry_forwards")
public class CarryForward {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "defect_id", nullable = true)
    private Defect defect;

    @ManyToOne
    @JoinColumn(name = "asset_id", nullable = true)
    private Asset asset;

    @Column(columnDefinition = "TEXT")
    private String reason;

    @Column(nullable = false, name = "carried_from_date")
    private LocalDate carriedFromDate;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = true, name = "status_symbol")
    private StatusSymbol statusSymbol;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = true)
    private CarryForwardStatus status;

    @Column(nullable = false, name = "created_date")
    private LocalDate createdDate;

    public CarryForward() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Defect getDefect() {
        return defect;
    }

    public void setDefect(Defect defect) {
        this.defect = defect;
    }

    public Asset getAsset() {
        return asset;
    }

    public void setAsset(Asset asset) {
        this.asset = asset;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public LocalDate getCarriedFromDate() {
        return carriedFromDate;
    }

    public void setCarriedFromDate(LocalDate carriedFromDate) {
        this.carriedFromDate = carriedFromDate;
    }

    public StatusSymbol getStatusSymbol() {
        return statusSymbol;
    }

    public void setStatusSymbol(StatusSymbol statusSymbol) {
        this.statusSymbol = statusSymbol;
    }

    public CarryForwardStatus getStatus() {
        return status;
    }

    public void setStatus(CarryForwardStatus status) {
        this.status = status;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

}
