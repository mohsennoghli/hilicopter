package ir.negahdar.heli.defect.model;

import com.fasterxml.jackson.annotation.JsonValue;

/**
 * DA Form 2408-13-1, Table 1-7 "System Code" (DA Pam 95-4, Sep 2026).
 */
public enum SystemCode {

    A("Aircraft/UAS"),
    E("Electrical"),
    H("Hoist"),
    O("Other"),
    P("UAS Payload"),
    U("UAS Ground Control Equip"),
    W("Armament");

    private final String description;

    SystemCode(String description) {
        this.description = description;
    }

    @JsonValue
    public String getCode() {
        return name();
    }

    public String getDescription() {
        return description;
    }
}
