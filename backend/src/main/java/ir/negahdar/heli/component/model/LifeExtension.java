package ir.negahdar.heli.component.model;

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
@Table(name = "life_extensions")
public class LifeExtension {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "part_id", nullable = false)
    private Part part;

    /** Limits before the extension (history — never overwritten). */
    @Column(name = "previous_limit_hours")
    private BigDecimal previousLimitHours;

    @Column(name = "previous_limit_cycles")
    private Integer previousLimitCycles;

    @Column(name = "previous_limit_date")
    private LocalDate previousLimitDate;

    /** Limits after the extension. */
    @Column(name = "new_limit_hours")
    private BigDecimal newLimitHours;

    @Column(name = "new_limit_cycles")
    private Integer newLimitCycles;

    @Column(name = "new_limit_date")
    private LocalDate newLimitDate;

    @Column(columnDefinition = "TEXT")
    private String reason;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = false)
    private ExtensionBasis basis;

    @Column(length = 200)
    private String authority;

    @Column(length = 100, name = "authority_reference")
    private String authorityReference;

    @Column(length = 100, name = "approved_by")
    private String approvedBy;

    @Column(name = "approved_date")
    private LocalDate approvedDate;

    @Column(name = "effective_date")
    private LocalDate effectiveDate;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = false)
    private LifeExtensionStatus status;

    @Column(nullable = false, name = "created_at")
    private LocalDateTime createdAt;

    public LifeExtension() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Part getPart() {
        return part;
    }

    public void setPart(Part part) {
        this.part = part;
    }

    public BigDecimal getPreviousLimitHours() {
        return previousLimitHours;
    }

    public void setPreviousLimitHours(BigDecimal previousLimitHours) {
        this.previousLimitHours = previousLimitHours;
    }

    public Integer getPreviousLimitCycles() {
        return previousLimitCycles;
    }

    public void setPreviousLimitCycles(Integer previousLimitCycles) {
        this.previousLimitCycles = previousLimitCycles;
    }

    public LocalDate getPreviousLimitDate() {
        return previousLimitDate;
    }

    public void setPreviousLimitDate(LocalDate previousLimitDate) {
        this.previousLimitDate = previousLimitDate;
    }

    public BigDecimal getNewLimitHours() {
        return newLimitHours;
    }

    public void setNewLimitHours(BigDecimal newLimitHours) {
        this.newLimitHours = newLimitHours;
    }

    public Integer getNewLimitCycles() {
        return newLimitCycles;
    }

    public void setNewLimitCycles(Integer newLimitCycles) {
        this.newLimitCycles = newLimitCycles;
    }

    public LocalDate getNewLimitDate() {
        return newLimitDate;
    }

    public void setNewLimitDate(LocalDate newLimitDate) {
        this.newLimitDate = newLimitDate;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public ExtensionBasis getBasis() {
        return basis;
    }

    public void setBasis(ExtensionBasis basis) {
        this.basis = basis;
    }

    public String getAuthority() {
        return authority;
    }

    public void setAuthority(String authority) {
        this.authority = authority;
    }

    public String getAuthorityReference() {
        return authorityReference;
    }

    public void setAuthorityReference(String authorityReference) {
        this.authorityReference = authorityReference;
    }

    public String getApprovedBy() {
        return approvedBy;
    }

    public void setApprovedBy(String approvedBy) {
        this.approvedBy = approvedBy;
    }

    public LocalDate getApprovedDate() {
        return approvedDate;
    }

    public void setApprovedDate(LocalDate approvedDate) {
        this.approvedDate = approvedDate;
    }

    public LocalDate getEffectiveDate() {
        return effectiveDate;
    }

    public void setEffectiveDate(LocalDate effectiveDate) {
        this.effectiveDate = effectiveDate;
    }

    public LifeExtensionStatus getStatus() {
        return status;
    }

    public void setStatus(LifeExtensionStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
