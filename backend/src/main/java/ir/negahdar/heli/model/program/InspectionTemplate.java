package ir.negahdar.heli.model.program;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import ir.negahdar.heli.model.reference.Reference;

/**
 * Inspection template per helicopter model (form 18-2408, CH-38): which
 * inspection items apply to a model, with frequency/reference overrides.
 * One row per (model, item) — enforced by the UNIQUE constraint in V8
 * and by the service. Applying a template row to a tail creates the
 * matching form -18 inspection for that aircraft.
 */
@Entity
@Table(name = "inspection_templates")
public class InspectionTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100, name = "helicopter_model")
    private String helicopterModel;

    @ManyToOne
    @JoinColumn(name = "item_inspection_id", nullable = false)
    private InspectionItem inspectionItem;

    @ManyToOne
    @JoinColumn(name = "reference_code", referencedColumnName = "reference_code")
    private Reference reference;

    @Column(name = "frequency_hours")
    private BigDecimal frequencyHours;

    @Column(name = "frequency_days")
    private Integer frequencyDays;

    @Column(name = "frequency_week")
    private Integer frequencyWeek;

    @Column(name = "frequency_month")
    private Integer frequencyMonth;

    @Column(name = "frequency_year")
    private Integer frequencyYear;

    @Column(nullable = false, name = "created_at")
    private LocalDateTime createdAt;

    public InspectionTemplate() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getHelicopterModel() {
        return helicopterModel;
    }

    public void setHelicopterModel(String helicopterModel) {
        this.helicopterModel = helicopterModel;
    }

    public InspectionItem getInspectionItem() {
        return inspectionItem;
    }

    public void setInspectionItem(InspectionItem inspectionItem) {
        this.inspectionItem = inspectionItem;
    }

    public Reference getReference() {
        return reference;
    }

    public void setReference(Reference reference) {
        this.reference = reference;
    }

    public BigDecimal getFrequencyHours() {
        return frequencyHours;
    }

    public void setFrequencyHours(BigDecimal frequencyHours) {
        this.frequencyHours = frequencyHours;
    }

    public Integer getFrequencyDays() {
        return frequencyDays;
    }

    public void setFrequencyDays(Integer frequencyDays) {
        this.frequencyDays = frequencyDays;
    }

    public Integer getFrequencyWeek() {
        return frequencyWeek;
    }

    public void setFrequencyWeek(Integer frequencyWeek) {
        this.frequencyWeek = frequencyWeek;
    }

    public Integer getFrequencyMonth() {
        return frequencyMonth;
    }

    public void setFrequencyMonth(Integer frequencyMonth) {
        this.frequencyMonth = frequencyMonth;
    }

    public Integer getFrequencyYear() {
        return frequencyYear;
    }

    public void setFrequencyYear(Integer frequencyYear) {
        this.frequencyYear = frequencyYear;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

}
