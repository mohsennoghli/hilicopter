package ir.negahdar.heli.defect.model;

import ir.negahdar.heli.common.StatusSymbol;
import ir.negahdar.heli.component.model.Part;
import ir.negahdar.heli.defect.service.impl.DefectServiceImpl;
import ir.negahdar.heli.unititem.model.Asset;
import ir.negahdar.heli.workorder.model.WorkOrder;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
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
import java.time.LocalTime;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "defects")
public class Defect {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "asset_id", nullable = true)
    private Asset asset;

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
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = true, name = "status_symbol")
    private StatusSymbol statusSymbol;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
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

    /**
     * The DA Form 2408-13 record this defect was reported on. A -13 is a
     * container holding the defects of one aircraft; new defects always
     * attach to the NEWEST open -13 of the asset. A defect carried
     * forward to the next -13 keeps its link to the -13 it came from —
     * the replacement defect is linked from carriedForwardTo.
     */
    @ManyToOne
    @JoinColumn(name = "form_13_id", nullable = true)
    private Form13Record form13;

    /**
     * The replacement defect created when this defect is carried forward
     * to the next -13. The replacement keeps the exact same title/name
     * (one name — no rename); only its -13 changes. Null unless this
     * defect was carried forward.
     */
    @ManyToOne
    @JoinColumn(name = "carried_forward_to_id", nullable = true)
    private Defect carriedForwardTo;

    /**
     * Transfer source (Phase B, CH-06/CH-22): the -18 inspection or -16
     * program this defect was transferred from. Null for manually
     * reported defects. Together with sourceId it is what makes the
     * transfer engine traceable — and it is NOT the idempotency guard;
     * that is the source row's TRANSFERRED status.
     */
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "source_type", length = 20)
    private DefectSourceType sourceType;

    /** Id of the inspection (-18) or program (-16) this defect came from. */
    @Column(name = "source_id")
    private Long sourceId;

    /**
     * Phase D (CH-26): grounding fault — the aircraft must not fly with
     * this fault open. A grounding fault can NEVER move to form -14
     * (enforced in DefectServiceImpl.deferDefect, in addition to the
     * existing X / circled X block).
     */
    @Column(nullable = false, name = "grounding")
    private Boolean grounding = false;

    /**
     * Phase D (CH-23): who assigned/changed the status symbol last, and
     * when. Set by the TI symbol-assignment step (PATCH /api/defects/{id}/symbol);
     * the create-time symbol does not fill these.
     */
    @Column(name = "symbol_assigned_by")
    private String symbolAssignedBy;

    @Column(name = "symbol_assigned_date")
    private LocalDate symbolAssignedDate;

    // ---- DA Form 2408-13-1, Fault Information Block, Part I ----
    // Codes come from DA Pam 95-4 Tables 1-4 to 1-9 (Sep 2026 form).
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "when_discovered")
    private WhenDiscoveredCode whenDiscovered;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "how_recognized")
    private HowRecognizedCode howRecognized;

    @Convert(converter = MalfunctionEffectCodeConverter.class)
    @Column(name = "malfunction_effect")
    private MalfunctionEffectCode malfunctionEffect;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "system_code")
    private SystemCode systemCode;

    @Column(name = "wuc")
    private String wuc;

    @Column(name = "functional_group_code")
    private String functionalGroupCode;

    @Column(name = "delay_reason", columnDefinition = "TEXT")
    private String delayReason;

    @Column(name = "time_discovered")
    private LocalTime timeDiscovered;

    // TODO: the CORROSION label is printed on the Sep 2026 form, but its
    // completion rule was not found in the sources read — unverified.
    @Column(name = "corrosion_flag")
    private Boolean corrosionFlag;

    // ---- DA Form 2408-13-1, Fault Information Block, Part II ----
    // Correcting Information. A fault is corrected only when the action is
    // complete and, for X / circled X, an independent TI signs "Insp OK".
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "action_code")
    private MaintenanceActionCode actionCode;

    @Column(name = "action_text", columnDefinition = "TEXT")
    private String actionText;

    @Column(name = "corrected_by")
    private String correctedBy;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "correcting_category")
    private MaintenanceCategory correctingCategory;

    @Column(name = "correcting_man_hours", precision = 10, scale = 2)
    private BigDecimal correctingManHours;

    @Column(name = "corrected_date")
    private LocalDate correctedDate;

    @Column(name = "ti_pid")
    private String tiPid;

    @Column(name = "ti_man_hours", precision = 10, scale = 2)
    private BigDecimal tiManHours;

    @Column(name = "insp_ok")
    private Boolean inspOk;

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

    public Asset getAsset() {
        return asset;
    }

    public void setAsset(Asset asset) {
        this.asset = asset;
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

    public Form13Record getForm13() {
        return form13;
    }

    public void setForm13(Form13Record form13) {
        this.form13 = form13;
    }

    public Defect getCarriedForwardTo() {
        return carriedForwardTo;
    }

    public void setCarriedForwardTo(Defect carriedForwardTo) {
        this.carriedForwardTo = carriedForwardTo;
    }

    public DefectSourceType getSourceType() {
        return sourceType;
    }

    public void setSourceType(DefectSourceType sourceType) {
        this.sourceType = sourceType;
    }

    public Long getSourceId() {
        return sourceId;
    }

    public void setSourceId(Long sourceId) {
        this.sourceId = sourceId;
    }

    public Boolean getGrounding() {
        return grounding;
    }

    public void setGrounding(Boolean grounding) {
        this.grounding = grounding;
    }

    public String getSymbolAssignedBy() {
        return symbolAssignedBy;
    }

    public void setSymbolAssignedBy(String symbolAssignedBy) {
        this.symbolAssignedBy = symbolAssignedBy;
    }

    public LocalDate getSymbolAssignedDate() {
        return symbolAssignedDate;
    }

    public void setSymbolAssignedDate(LocalDate symbolAssignedDate) {
        this.symbolAssignedDate = symbolAssignedDate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public WhenDiscoveredCode getWhenDiscovered() {
        return whenDiscovered;
    }

    public void setWhenDiscovered(WhenDiscoveredCode whenDiscovered) {
        this.whenDiscovered = whenDiscovered;
    }

    public HowRecognizedCode getHowRecognized() {
        return howRecognized;
    }

    public void setHowRecognized(HowRecognizedCode howRecognized) {
        this.howRecognized = howRecognized;
    }

    public MalfunctionEffectCode getMalfunctionEffect() {
        return malfunctionEffect;
    }

    public void setMalfunctionEffect(MalfunctionEffectCode malfunctionEffect) {
        this.malfunctionEffect = malfunctionEffect;
    }

    public SystemCode getSystemCode() {
        return systemCode;
    }

    public void setSystemCode(SystemCode systemCode) {
        this.systemCode = systemCode;
    }

    public String getWuc() {
        return wuc;
    }

    public void setWuc(String wuc) {
        this.wuc = wuc;
    }

    public String getFunctionalGroupCode() {
        return functionalGroupCode;
    }

    public void setFunctionalGroupCode(String functionalGroupCode) {
        this.functionalGroupCode = functionalGroupCode;
    }

    public String getDelayReason() {
        return delayReason;
    }

    public void setDelayReason(String delayReason) {
        this.delayReason = delayReason;
    }

    public LocalTime getTimeDiscovered() {
        return timeDiscovered;
    }

    public void setTimeDiscovered(LocalTime timeDiscovered) {
        this.timeDiscovered = timeDiscovered;
    }

    public Boolean getCorrosionFlag() {
        return corrosionFlag;
    }

    public void setCorrosionFlag(Boolean corrosionFlag) {
        this.corrosionFlag = corrosionFlag;
    }

    public MaintenanceActionCode getActionCode() {
        return actionCode;
    }

    public void setActionCode(MaintenanceActionCode actionCode) {
        this.actionCode = actionCode;
    }

    public String getActionText() {
        return actionText;
    }

    public void setActionText(String actionText) {
        this.actionText = actionText;
    }

    public String getCorrectedBy() {
        return correctedBy;
    }

    public void setCorrectedBy(String correctedBy) {
        this.correctedBy = correctedBy;
    }

    public MaintenanceCategory getCorrectingCategory() {
        return correctingCategory;
    }

    public void setCorrectingCategory(MaintenanceCategory correctingCategory) {
        this.correctingCategory = correctingCategory;
    }

    public BigDecimal getCorrectingManHours() {
        return correctingManHours;
    }

    public void setCorrectingManHours(BigDecimal correctingManHours) {
        this.correctingManHours = correctingManHours;
    }

    public LocalDate getCorrectedDate() {
        return correctedDate;
    }

    public void setCorrectedDate(LocalDate correctedDate) {
        this.correctedDate = correctedDate;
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

}
