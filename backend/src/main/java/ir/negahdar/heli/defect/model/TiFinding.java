package ir.negahdar.heli.defect.model;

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
import java.math.BigDecimal;
import java.time.LocalDateTime;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import ir.negahdar.heli.program.model.InspectionContext;

/**
 * A technical-inspection finding on DA Form 2408-13-3 (the QC form).
 *
 * <p>Every TI is recorded here — acceptance, phase completion, in-process
 * and final inspections — and the finding is also entered in the LIS.
 * Scheduled inspections and test flights at field level NEVER go on a
 * -13-3; they go on a -13-1. The -13-3 is never used for field-level
 * scheduled inspections, test flights, or directive compliance, except
 * in-shop component repair.
 */
@Entity
@Table(name = "ti_findings")
public class TiFinding {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "defect_id", nullable = false)
    private Defect defect;

    @Column(name = "organization")
    private String organization;

    @Column(name = "type_inspection")
    private String typeInspection;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "inspection_context")
    private InspectionContext inspectionContext;

    @Column(name = "findings", columnDefinition = "TEXT")
    private String findings;

    @Column(name = "ti_pid")
    private String tiPid;

    @Column(name = "ti_man_hours", precision = 10, scale = 2)
    private BigDecimal tiManHours;

    @Column(name = "insp_ok")
    private Boolean inspOk;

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

    public String getOrganization() {
        return organization;
    }

    public void setOrganization(String organization) {
        this.organization = organization;
    }

    public String getTypeInspection() {
        return typeInspection;
    }

    public void setTypeInspection(String typeInspection) {
        this.typeInspection = typeInspection;
    }

    public InspectionContext getInspectionContext() {
        return inspectionContext;
    }

    public void setInspectionContext(InspectionContext inspectionContext) {
        this.inspectionContext = inspectionContext;
    }

    public String getFindings() {
        return findings;
    }

    public void setFindings(String findings) {
        this.findings = findings;
    }

    public String getTiPid() {
        return tiPid;
    }

    public void setTiPid(String tiPid) {
        this.tiPid = tiPid;
    }

    public BigDecimal getTiManHours() {
        return tiManHours;
    }

    public void setTiManHours(BigDecimal tiManHours) {
        this.tiManHours = tiManHours;
    }

    public Boolean getInspOk() {
        return inspOk;
    }

    public void setInspOk(Boolean inspOk) {
        this.inspOk = inspOk;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
