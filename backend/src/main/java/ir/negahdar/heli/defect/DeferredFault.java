package ir.negahdar.heli.defect;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * A fault deferred to DA Form 2408-14-1 (paper units).
 *
 * <p>Only faults that do not affect safe operation may be deferred; a
 * grounding X or circled X fault shall NEVER be entered on a -14-1
 * (enforced in {@link DefectServiceImpl#deferDefect}). The aircraft status
 * on the 2408-13 must still reflect the most serious open symbol — deferral
 * does not clear the symbol. The fault must be re-entered on the current
 * -13-1 by {@link #reEnterByDate}; a re-entered fault is entered as a new
 * fault and references the -14-1.
 */
@Entity
@Table(name = "deferred_faults")
public class DeferredFault {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "defect_id", nullable = false)
    private Defect defect;

    @Column(name = "reason_for_delay", columnDefinition = "TEXT", nullable = false)
    private String reasonForDelay;

    @Column(name = "authorised_by", nullable = false)
    private String authorisedBy;

    @Column(name = "authorisation_date", nullable = false)
    private LocalDate authorisationDate;

    @Column(name = "re_enter_by_date", nullable = false)
    private LocalDate reEnterByDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "re_entered_fault_id")
    private Defect reEnteredFault;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "status", nullable = false)
    private DeferredFaultStatus status;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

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

    public String getReasonForDelay() {
        return reasonForDelay;
    }

    public void setReasonForDelay(String reasonForDelay) {
        this.reasonForDelay = reasonForDelay;
    }

    public String getAuthorisedBy() {
        return authorisedBy;
    }

    public void setAuthorisedBy(String authorisedBy) {
        this.authorisedBy = authorisedBy;
    }

    public LocalDate getAuthorisationDate() {
        return authorisationDate;
    }

    public void setAuthorisationDate(LocalDate authorisationDate) {
        this.authorisationDate = authorisationDate;
    }

    public LocalDate getReEnterByDate() {
        return reEnterByDate;
    }

    public void setReEnterByDate(LocalDate reEnterByDate) {
        this.reEnterByDate = reEnterByDate;
    }

    public Defect getReEnteredFault() {
        return reEnteredFault;
    }

    public void setReEnteredFault(Defect reEnteredFault) {
        this.reEnteredFault = reEnteredFault;
    }

    public DeferredFaultStatus getStatus() {
        return status;
    }

    public void setStatus(DeferredFaultStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
