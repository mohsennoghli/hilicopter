package ir.negahdar.heli.defect.model;

import ir.negahdar.heli.component.model.Part;

/**
 * Maintenance category used on DA Form 2408-13-1 (Part II) and 2408-13-2:
 * F = field-level maintenance, D = depot-level maintenance.
 */
public enum MaintenanceCategory {

    F("Field"),
    D("Depot");

    private final String description;

    MaintenanceCategory(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
