package ir.negahdar.heli.defect;

import java.util.List;

/** Defect operations: report (-13), list, and recurring-defect (-14) reporting. */
public interface DefectService {

    List<DefectDto> list(Long helicopterId, DefectStatus status);

    DefectDto create(DefectRequest request);

    List<RecurringDefectDto> listRecurring();

    /** Number of OPEN defects for one helicopter (used by the unit-item list view). */
    long countOpenByHelicopterId(Long helicopterId);
}
