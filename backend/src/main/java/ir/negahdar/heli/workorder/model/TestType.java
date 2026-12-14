package ir.negahdar.heli.workorder.model;

/** How the result of repair work is tested (DA Pam 95-4 / TAMMS-A).
 *  GROUND_RUN: engine/APU ground run. OPERATIONAL_CHECK: system check on the
 *  ground. MAINTENANCE_TEST_FLIGHT: flight to prove airworthiness after
 *  maintenance. TI_INSPECTION: independent technical-inspector sign-off
 *  (DA Form 2408-13-3); the inspector must not have done the repair work. */
public enum TestType {
    GROUND_RUN,
    OPERATIONAL_CHECK,
    MAINTENANCE_TEST_FLIGHT,
    TI_INSPECTION
}
