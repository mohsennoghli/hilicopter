package ir.negahdar.heli.model.component;

/** Basis on which a life-limited component's life is extended (DA Pam 95-4:
 *  only with engineering-authority approval, recorded on the 2408-16). */
public enum ExtensionBasis {
    INSPECTION,
    OVERHAUL,
    ENGINEERING_ORDER,
    MANUFACTURER_SB
}
