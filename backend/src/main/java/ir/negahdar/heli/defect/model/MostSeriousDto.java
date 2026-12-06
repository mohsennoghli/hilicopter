package ir.negahdar.heli.defect.model;

import ir.negahdar.heli.common.StatusSymbol;

/**
 * The DA Form 2408-13 System Status summary for one asset: the most
 * serious open status symbol, from real defect data. Severity order:
 * X &gt; circled X &gt; dash &gt; diagonal. Deferred faults still count —
 * deferral does not clear the symbol; carried-forward and closed faults
 * do not. A null symbol means no open fault (on the paper form the
 * last-name initial is entered instead).
 */
public record MostSeriousDto(
        Long assetId,
        String assetCode,
        StatusSymbol symbol,
        Long defectId,
        String defectTitle) {
}
