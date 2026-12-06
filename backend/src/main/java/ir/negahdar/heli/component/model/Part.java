package ir.negahdar.heli.component.model;

import ir.negahdar.heli.unititem.model.Assembly;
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
@Table(name = "parts")
public class Part {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "assembly_id", nullable = true)
    private Assembly assembly;

    @Column(nullable = false, length = 100, name = "part_number")
    private String partNumber;

    @Column(nullable = false, unique = true, length = 100, name = "serial_number")
    private String serialNumber;

    @Column(nullable = false, length = 200)
    private String nomenclature;

    @Column(length = 100)
    private String manufacturer;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = true)
    private PartStatus status;

    @Column(nullable = false, name = "tsn_hours")
    private BigDecimal tsnHours;

    @Column(nullable = false, name = "csn_cycles")
    private Integer csnCycles;

    @Column(nullable = false, name = "tso_hours")
    private BigDecimal tsoHours;

    @Column(name = "life_limit_hours")
    private BigDecimal lifeLimitHours;

    @Column(name = "life_limit_cycles")
    private Integer lifeLimitCycles;

    @Column(name = "life_limit_date")
    private LocalDate lifeLimitDate;

    @Column(nullable = false, name = "is_life_limited")
    private Boolean lifeLimited;

    @Column(length = 100, name = "release_cert_number")
    private String releaseCertNumber;

    @Column(name = "installed_date")
    private LocalDate installedDate;

    @Column(name = "hours_at_install")
    private BigDecimal hoursAtInstall;

    @Column(name = "cycles_at_install")
    private Integer cyclesAtInstall;

    @Column(length = 100, name = "ad_sb_status")
    private String adSbStatus;

    @Column(nullable = false, name = "created_at")
    private LocalDateTime createdAt;

    public Part() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Assembly getAssembly() {
        return assembly;
    }

    public void setAssembly(Assembly assembly) {
        this.assembly = assembly;
    }

    public String getPartNumber() {
        return partNumber;
    }

    public void setPartNumber(String partNumber) {
        this.partNumber = partNumber;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getNomenclature() {
        return nomenclature;
    }

    public void setNomenclature(String nomenclature) {
        this.nomenclature = nomenclature;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public PartStatus getStatus() {
        return status;
    }

    public void setStatus(PartStatus status) {
        this.status = status;
    }

    public BigDecimal getTsnHours() {
        return tsnHours;
    }

    public void setTsnHours(BigDecimal tsnHours) {
        this.tsnHours = tsnHours;
    }

    public Integer getCsnCycles() {
        return csnCycles;
    }

    public void setCsnCycles(Integer csnCycles) {
        this.csnCycles = csnCycles;
    }

    public BigDecimal getTsoHours() {
        return tsoHours;
    }

    public void setTsoHours(BigDecimal tsoHours) {
        this.tsoHours = tsoHours;
    }

    public BigDecimal getLifeLimitHours() {
        return lifeLimitHours;
    }

    public void setLifeLimitHours(BigDecimal lifeLimitHours) {
        this.lifeLimitHours = lifeLimitHours;
    }

    public Integer getLifeLimitCycles() {
        return lifeLimitCycles;
    }

    public void setLifeLimitCycles(Integer lifeLimitCycles) {
        this.lifeLimitCycles = lifeLimitCycles;
    }

    public LocalDate getLifeLimitDate() {
        return lifeLimitDate;
    }

    public void setLifeLimitDate(LocalDate lifeLimitDate) {
        this.lifeLimitDate = lifeLimitDate;
    }

    public Boolean getLifeLimited() {
        return lifeLimited;
    }

    public void setLifeLimited(Boolean lifeLimited) {
        this.lifeLimited = lifeLimited;
    }

    public String getReleaseCertNumber() {
        return releaseCertNumber;
    }

    public void setReleaseCertNumber(String releaseCertNumber) {
        this.releaseCertNumber = releaseCertNumber;
    }

    public LocalDate getInstalledDate() {
        return installedDate;
    }

    public void setInstalledDate(LocalDate installedDate) {
        this.installedDate = installedDate;
    }

    public BigDecimal getHoursAtInstall() {
        return hoursAtInstall;
    }

    public void setHoursAtInstall(BigDecimal hoursAtInstall) {
        this.hoursAtInstall = hoursAtInstall;
    }

    public Integer getCyclesAtInstall() {
        return cyclesAtInstall;
    }

    public void setCyclesAtInstall(Integer cyclesAtInstall) {
        this.cyclesAtInstall = cyclesAtInstall;
    }

    public String getAdSbStatus() {
        return adSbStatus;
    }

    public void setAdSbStatus(String adSbStatus) {
        this.adSbStatus = adSbStatus;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

}
