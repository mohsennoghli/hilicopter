package ir.negahdar.heli.defect.model;

import com.fasterxml.jackson.annotation.JsonValue;
import ir.negahdar.heli.program.model.Inspection;

/**
 * DA Form 2408-13-1, Table 1-4 "When Discovered" (DA Pam 95-4, Sep 2026).
 * Full list as printed on DA Form 2408; the four most common codes are
 * G (flight), T (preflight), U (thru-flight), V (postflight).
 */
public enum WhenDiscoveredCode {

    B("Handling"),
    D("Depot Level Repair"),
    E("Storage"),
    G("Flight"),
    H("Phase/PPM/Inspection"),
    J("Calibration"),
    K("Unscheduled Maintenance"),
    L("Maintenance Oper Check"),
    M("Maintenance Test Flight/Functional Check Flight"),
    N("AOAP Results"),
    O("Special Inspection"),
    P("Diagnostic Test"),
    Q("Servicing"),
    R("Rearmament"),
    S("Reconfiguration"),
    T("Pre Flight Inspection"),
    U("Thru Flight Inspection"),
    V("Post Flight Inspection"),
    W("Acceptance Inspection"),
    X("Daily/PMS Inspection"),
    Y("Intermediate Inspection"),
    Z("Periodic Inspection");

    private final String description;

    WhenDiscoveredCode(String description) {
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
