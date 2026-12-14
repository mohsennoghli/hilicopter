package ir.negahdar.heli.reference.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Standard (recurring) failure mode for a helicopter type, transcribed
 * from investigation reports (TSB, NTSB, AAIB and similar sources).
 * Investigation-reported modes ONLY — these are NOT statistical failure
 * rates: no public source provides a rate, so isStatisticalRate is
 * always false for the seeded rows. Records with sourceKind NO_DATA or
 * EXCLUDED_NOTE exist so the gap is explicit, not silent.
 */
@Entity
@Table(name = "standard_failures")
public class StandardFailure {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50, name = "code")
    private String code;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(length = 100, name = "system_area")
    private String systemArea;

    @Column(length = 10, name = "ata_chapter")
    private String ataChapter;

    @Column(columnDefinition = "TEXT", name = "applicable_types")
    private String applicableTypes;

    @Column(columnDefinition = "TEXT")
    private String basis;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, length = 30, name = "source_kind")
    private String sourceKind;

    @Column(length = 200, name = "source_name")
    private String sourceName;

    @Column(columnDefinition = "TEXT", name = "source_url")
    private String sourceUrl;

    @Column(nullable = false, name = "is_statistical_rate")
    private boolean statisticalRate;

    public StandardFailure() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSystemArea() {
        return systemArea;
    }

    public void setSystemArea(String systemArea) {
        this.systemArea = systemArea;
    }

    public String getAtaChapter() {
        return ataChapter;
    }

    public void setAtaChapter(String ataChapter) {
        this.ataChapter = ataChapter;
    }

    public String getApplicableTypes() {
        return applicableTypes;
    }

    public void setApplicableTypes(String applicableTypes) {
        this.applicableTypes = applicableTypes;
    }

    public String getBasis() {
        return basis;
    }

    public void setBasis(String basis) {
        this.basis = basis;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSourceKind() {
        return sourceKind;
    }

    public void setSourceKind(String sourceKind) {
        this.sourceKind = sourceKind;
    }

    public String getSourceName() {
        return sourceName;
    }

    public void setSourceName(String sourceName) {
        this.sourceName = sourceName;
    }

    public String getSourceUrl() {
        return sourceUrl;
    }

    public void setSourceUrl(String sourceUrl) {
        this.sourceUrl = sourceUrl;
    }

    public boolean isStatisticalRate() {
        return statisticalRate;
    }

    public void setStatisticalRate(boolean statisticalRate) {
        this.statisticalRate = statisticalRate;
    }

}
