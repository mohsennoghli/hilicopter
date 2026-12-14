package ir.negahdar.heli.model.defect;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import ir.negahdar.heli.model.program.Inspection;
import ir.negahdar.heli.model.directive.Modification;

/**
 * DA Form 2408-13-1, Table 1-8 "Maintenance Action Code" (DA Pam 95-4,
 * Sep 2026). The first repair action (on the -13-1) is entered here; the
 * second action (on the -13-2) is entered on that form. Note there is no
 * "V" code in Table 1-8 — the letter codes run A-U, then W, X, Y.
 */
public enum MaintenanceActionCode {

    A("A", "Replaced"),
    B("B", "Adjusted"),
    C("C", "Repaired"),
    D("D", "Manufacture/Fabrication"),
    E("E", "Services"),
    F("F", "Initial Inspection"),
    G("G", "Final Inspection"),
    H("H", "MWO/RSN Applied"),
    I("I", "Corrosion Removal/Clean/Wash"),
    J("J", "Tested"),
    K("K", "In Process Inspection"),
    L("L", "Removed and Reinstalled"),
    M("M", "Checked NRTS"),
    N("N", "Checked–Not Repairable"),
    O("O", "Overhauled/Rebuilt/Remanufactured"),
    P("P", "Checked–Serviceable"),
    Q("Q", "MWO/RSN Removal"),
    R("R", "Removed"),
    S("S", "Installed"),
    T("T", "SOF/ASAM/TB SOU/TB Compliance"),
    U("U", "Decontamination"),
    W("W", "Hour Meter Change"),
    X("X", "Gun Change"),
    Y("Y", "Special Mission Alteration Apply/Applied"),
    N1("1", "Servicing–Scheduled"),
    N2("2", "Servicing–Unscheduled"),
    N3("3", "PMD/PMS/PMS-1"),
    N4("4", "Maintenance Test Flight/MOC"),
    N5("5", "Periodic/Phase/PPM Inspection"),
    N6("6", "Special Inspection"),
    N7("7", "Ground Handling"),
    N8("8", "SAMS Unique Code"),
    N9("9", "Modification by Replacement");

    private final String code;
    private final String description;

    MaintenanceActionCode(String code, String description) {
        this.code = code;
        this.description = description;
    }

    @JsonValue
    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    @JsonCreator
    public static MaintenanceActionCode fromCode(String code) {
        for (MaintenanceActionCode value : values()) {
            if (value.code.equals(code)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown maintenance action code: " + code);
    }
}
