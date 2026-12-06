package ir.negahdar.heli.defect.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * DA Form 2408-13-1, Table 1-6 "Malfunction Effect" (DA Pam 95-4, Sep 2026).
 * Code 8 (incident/accident) triggers the Army serious-incident process;
 * codes 5, 6, 7 are the three abort/landing outcomes.
 */
public enum MalfunctionEffectCode {

    EFF_1(1, "No Malfunction"),
    EFF_2(2, "No Effect"),
    EFF_3(3, "Partial Failure"),
    EFF_4(4, "Reduced Performance"),
    EFF_5(5, "Mission Abort"),
    EFF_6(6, "Precautionary Landing"),
    EFF_7(7, "Forced Landing"),
    EFF_8(8, "Incident/Accident"),
    EFF_9(9, "Off Aircraft Maintenance");

    private final int code;
    private final String description;

    MalfunctionEffectCode(int code, String description) {
        this.code = code;
        this.description = description;
    }

    @JsonValue
    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    @JsonCreator
    public static MalfunctionEffectCode fromCode(int code) {
        for (MalfunctionEffectCode value : values()) {
            if (value.code == code) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown malfunction effect code: " + code);
    }
}
