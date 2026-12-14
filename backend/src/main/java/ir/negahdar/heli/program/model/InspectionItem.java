package ir.negahdar.heli.program.model;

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
import ir.negahdar.heli.reference.model.Reference;

/**
 * Inspection item master (form 18-2408, CH-37): one standard inspection
 * definition — description, reference and frequency — so that form -18
 * entries pick an item instead of free-typing a title (same titles
 * everywhere, fewer typos). Frequency is hours OR days/weeks/months/
 * years, whichever comes first.
 */
@Entity
@Table(name = "inspection_items")
public class InspectionItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 500)
    private String description;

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

    public InspectionItem() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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
