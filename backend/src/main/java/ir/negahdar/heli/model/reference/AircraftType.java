package ir.negahdar.heli.model.reference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Aircraft type defined once for the whole system. The code is the
 * unique 10-digit numeric "Modreska" code of the type.
 */
@Entity
@Table(name = "aircraft_types")
public class AircraftType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Modreska code: exactly 10 digits, unique. */
    @Column(nullable = false, unique = true, length = 10)
    private String code;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(length = 100)
    private String manufacturer;

    /** Role of the type: transport, attack, naval, training, ... */
    @Column(length = 100)
    private String role;

    @Column(name = "engine_count")
    private Integer engineCount;

    @Column(length = 500)
    private String description;

    public AircraftType() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public Integer getEngineCount() { return engineCount; }
    public void setEngineCount(Integer engineCount) { this.engineCount = engineCount; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
