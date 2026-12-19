package ir.negahdar.heli.model.component;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.math.BigDecimal;

/**
 * One entry of the parts bank of an aircraft type. A sub-assembly part
 * attached to a helicopter is picked from this bank and then given its
 * own unique serial number.
 */
@Entity
@Table(name = "part_catalog",
        uniqueConstraints = @UniqueConstraint(name = "uq_part_catalog_type_part",
                columnNames = {"aircraft_type_code", "part_number"}))
public class PartCatalogItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Modreska code of the aircraft type this part belongs to. */
    @Column(nullable = false, length = 10, name = "aircraft_type_code")
    private String aircraftTypeCode;

    @Column(nullable = false, length = 100, name = "part_number")
    private String partNumber;

    @Column(nullable = false, length = 200)
    private String nomenclature;

    @Column(length = 100)
    private String manufacturer;

    @Column(name = "life_limit_hours")
    private BigDecimal lifeLimitHours;

    @Column(name = "life_limit_cycles")
    private Integer lifeLimitCycles;

    /** Parent assembly the part belongs to (e.g. Main Rotor). */
    @Column(length = 200, name = "assembly_name")
    private String assemblyName;

    @Column(length = 100)
    private String position;

    public PartCatalogItem() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getAircraftTypeCode() { return aircraftTypeCode; }
    public void setAircraftTypeCode(String aircraftTypeCode) { this.aircraftTypeCode = aircraftTypeCode; }
    public String getPartNumber() { return partNumber; }
    public void setPartNumber(String partNumber) { this.partNumber = partNumber; }
    public String getNomenclature() { return nomenclature; }
    public void setNomenclature(String nomenclature) { this.nomenclature = nomenclature; }
    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }
    public BigDecimal getLifeLimitHours() { return lifeLimitHours; }
    public void setLifeLimitHours(BigDecimal lifeLimitHours) { this.lifeLimitHours = lifeLimitHours; }
    public Integer getLifeLimitCycles() { return lifeLimitCycles; }
    public void setLifeLimitCycles(Integer lifeLimitCycles) { this.lifeLimitCycles = lifeLimitCycles; }
    public String getAssemblyName() { return assemblyName; }
    public void setAssemblyName(String assemblyName) { this.assemblyName = assemblyName; }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
}
