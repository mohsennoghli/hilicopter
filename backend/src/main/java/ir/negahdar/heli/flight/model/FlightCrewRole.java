package ir.negahdar.heli.flight.model;

/**
 * Flight crew roles on form 12-2408 (CH-14, NET-LOG-MNT-01 control 2 of
 * 4-3-1): pilot, co-pilot, crew chief, troubleshooter, technical
 * inspector, and passenger — a record may carry several passengers.
 */
public enum FlightCrewRole {
    PILOT,
    CO_PILOT,
    CREW_CHIEF,
    TROUBLESHOOTER,
    TI,
    PASSENGER
}
