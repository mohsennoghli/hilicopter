package ir.negahdar.heli.flight.model;

/**
 * Minutes-to-tenths conversion for form 12-2408 (CH-18, NET-LOG-MNT-01
 * control 1 of 4-3-1): every 6 minutes is one tenth of an hour when flight
 * time is transferred to form -13 and to the aircraft totals.
 */
public final class FlightTimeUtil {

    private FlightTimeUtil() {
    }

    /**
     * Minutes as tenths of an hour: 1–6 minutes = 1 tenth, 7–12 = 2, …,
     * 55–60 = 10; 0 minutes = 0 tenths.
     */
    public static int minutesToTenths(int minutes) {
        if (minutes <= 0) {
            return 0;
        }
        return (minutes + 5) / 6;
    }

    /** Flight hours + minutes as decimal hours, minutes converted to tenths. */
    public static java.math.BigDecimal toHours(int hours, int minutes) {
        return java.math.BigDecimal.valueOf(hours)
                .add(java.math.BigDecimal.valueOf(minutesToTenths(minutes), 1));
    }
}
