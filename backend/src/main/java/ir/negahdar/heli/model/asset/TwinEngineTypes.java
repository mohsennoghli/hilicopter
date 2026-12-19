package ir.negahdar.heli.model.asset;

import java.util.Set;

/**
 * Twin-engine types of the Iranian fleet (CC-02, doc control 4). The set
 * follows the real engine configuration of our 14 types: CH-47C, AH-1J,
 * Bell 212, Mi-17, Mi-171, Mi-24, Mi-28NE, SH-3D and RH-53D are genuinely
 * twin-engine; Bell 214A, AB-206, AB-205, Shahed 285 and Shahed 278 are
 * single-engine. The docs name Chinook, 209 and Cobra as the twin-engine
 * examples; the set above is the same rule applied to all 14 types.
 * The frontend does NOT duplicate this list — it derives twin-engine from
 * the engines rows (two rows means twin).
 *
 * This list is only the fallback: the engine count of the type in the
 * central aircraft-types registry decides first (2 or more means
 * twin-engine), so a newly defined twin-engine type gets two engines
 * without a code change. This set covers a type that is missing from
 * the registry or has no engine count recorded there.
 */
public final class TwinEngineTypes {

    public static final Set<String> TYPES = Set.of(
            "CH-47C", "AH-1J", "Bell 212", "Mi-17", "Mi-171",
            "Mi-24", "Mi-28NE", "SH-3D", "RH-53D");

    private TwinEngineTypes() {
    }

    public static boolean isTwinEngine(String type) {
        return type != null && TYPES.contains(type.trim());
    }
}
