package ir.negahdar.heli.model.defect;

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
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

/**
 * One recorded status-symbol event on a defect (Form 13 stage 1).
 * The symbol on the defect is never changed without a row here.
 *
 * Access control is deliberately not implemented yet: actorName and
 * actorRole snapshot who acted (free text today), and actorUserId is
 * the empty hook the future authenticated user will fill, so adding
 * role-based access later changes only where the identity comes from,
 * not this model or the service logic.
 */
@Entity
@Table(name = "defect_symbol_history")
public class DefectSymbolHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "defect_id", nullable = false)
    private Defect defect;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = false, name = "event_type", length = 30)
    private SymbolEventType eventType;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "from_symbol", length = 20)
    private StatusSymbol fromSymbol;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "to_symbol", length = 20)
    private StatusSymbol toSymbol;

    @Column(name = "actor_name", length = 200)
    private String actorName;

    @Column(name = "actor_role", length = 50)
    private String actorRole;

    /** Future authenticated user id; always null until access control exists. */
    @Column(name = "actor_user_id")
    private Long actorUserId;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = false, length = 30)
    private SymbolEventSource source;

    @Column(columnDefinition = "TEXT")
    private String reason;

    /** Flight that caused the event (future automatic upgrade); null in stage 1. */
    @Column(name = "flight_record_id")
    private Long flightRecordId;

    /** Origin defect when this row came from a carry-forward / -14 re-entry copy. */
    @Column(name = "source_defect_id")
    private Long sourceDefectId;

    @Column(nullable = false, name = "created_at")
    private LocalDateTime createdAt;

    public DefectSymbolHistory() {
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

    public SymbolEventType getEventType() {
        return eventType;
    }

    public void setEventType(SymbolEventType eventType) {
        this.eventType = eventType;
    }

    public StatusSymbol getFromSymbol() {
        return fromSymbol;
    }

    public void setFromSymbol(StatusSymbol fromSymbol) {
        this.fromSymbol = fromSymbol;
    }

    public StatusSymbol getToSymbol() {
        return toSymbol;
    }

    public void setToSymbol(StatusSymbol toSymbol) {
        this.toSymbol = toSymbol;
    }

    public String getActorName() {
        return actorName;
    }

    public void setActorName(String actorName) {
        this.actorName = actorName;
    }

    public String getActorRole() {
        return actorRole;
    }

    public void setActorRole(String actorRole) {
        this.actorRole = actorRole;
    }

    public Long getActorUserId() {
        return actorUserId;
    }

    public void setActorUserId(Long actorUserId) {
        this.actorUserId = actorUserId;
    }

    public SymbolEventSource getSource() {
        return source;
    }

    public void setSource(SymbolEventSource source) {
        this.source = source;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public Long getFlightRecordId() {
        return flightRecordId;
    }

    public void setFlightRecordId(Long flightRecordId) {
        this.flightRecordId = flightRecordId;
    }

    public Long getSourceDefectId() {
        return sourceDefectId;
    }

    public void setSourceDefectId(Long sourceDefectId) {
        this.sourceDefectId = sourceDefectId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
