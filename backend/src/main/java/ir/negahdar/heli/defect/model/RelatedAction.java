package ir.negahdar.heli.defect.model;

import ir.negahdar.heli.common.StatusSymbol;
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

/**
 * One related maintenance action on DA Form 2408-13-2.
 *
 * <p>The -13-2 holds exactly ONE major fault per form; one related action
 * per line. Man-hours are recorded per task and per person and roll up to
 * the parent -13-1 fault's HRS. Related actions are NEVER carried forward
 * separately — the fault they belong to is carried forward, not the actions.
 */
@Entity
@Table(name = "related_actions")
public class RelatedAction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "defect_id", nullable = false)
    private Defect defect;

    @Column(name = "line_no", nullable = false)
    private Integer lineNo;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "sta_symbol")
    private StatusSymbol staSymbol;

    @Column(name = "related_action_text", columnDefinition = "TEXT", nullable = false)
    private String relatedActionText;

    @Column(name = "action_text", columnDefinition = "TEXT")
    private String actionText;

    @Column(name = "performer_pid")
    private String performerPid;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "category")
    private MaintenanceCategory category;

    @Column(name = "mmh", precision = 10, scale = 2)
    private BigDecimal mmh;

    @Column(name = "sta_initialled", nullable = false)
    private boolean staInitialled;

    @Column(name = "satisfactory")
    private Boolean satisfactory;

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

    public Integer getLineNo() {
        return lineNo;
    }

    public void setLineNo(Integer lineNo) {
        this.lineNo = lineNo;
    }

    public StatusSymbol getStaSymbol() {
        return staSymbol;
    }

    public void setStaSymbol(StatusSymbol staSymbol) {
        this.staSymbol = staSymbol;
    }

    public String getRelatedActionText() {
        return relatedActionText;
    }

    public void setRelatedActionText(String relatedActionText) {
        this.relatedActionText = relatedActionText;
    }

    public String getActionText() {
        return actionText;
    }

    public void setActionText(String actionText) {
        this.actionText = actionText;
    }

    public String getPerformerPid() {
        return performerPid;
    }

    public void setPerformerPid(String performerPid) {
        this.performerPid = performerPid;
    }

    public MaintenanceCategory getCategory() {
        return category;
    }

    public void setCategory(MaintenanceCategory category) {
        this.category = category;
    }

    public BigDecimal getMmh() {
        return mmh;
    }

    public void setMmh(BigDecimal mmh) {
        this.mmh = mmh;
    }

    public boolean isStaInitialled() {
        return staInitialled;
    }

    public void setStaInitialled(boolean staInitialled) {
        this.staInitialled = staInitialled;
    }

    public Boolean getSatisfactory() {
        return satisfactory;
    }

    public void setSatisfactory(Boolean satisfactory) {
        this.satisfactory = satisfactory;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
