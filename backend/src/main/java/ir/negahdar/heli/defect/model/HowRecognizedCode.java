package ir.negahdar.heli.defect.model;

import com.fasterxml.jackson.annotation.JsonValue;
import ir.negahdar.heli.program.model.Inspection;

/**
 * DA Form 2408-13-1, Table 1-5 "How Recognized" (DA Pam 95-4, Sep 2026).
 *
 * <p>WARNING: only the ten values below were confirmed by the Sep 2026 form
 * extraction; the full Table 1-5 continues beyond the excerpt the research
 * could read. TODO: obtain the full table from DA Pam 95-4 and widen this
 * enum before treating it as complete.
 */
public enum HowRecognizedCode {

    A("Aerodynamic/Vibration"),
    B("Audio/Hearing"),
    C("Standard Cockpit Instruments"),
    D("Onboard Test Equipment"),
    F("Ground Support Test Equipment"),
    G("Visual"),
    H("Odor"),
    K("Feel"),
    M("Off Aircraft Maintenance"),
    O("Special Inspection");

    private final String description;

    HowRecognizedCode(String description) {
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
