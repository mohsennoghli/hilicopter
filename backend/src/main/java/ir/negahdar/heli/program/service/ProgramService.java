package ir.negahdar.heli.program.service;

import ir.negahdar.heli.program.model.ActivityCardDto;
import ir.negahdar.heli.program.model.ActivityCardRequest;
import ir.negahdar.heli.program.model.InspectionCompleteRequest;
import ir.negahdar.heli.program.model.InspectionDto;
import ir.negahdar.heli.program.model.InspectionDueCalculator;
import ir.negahdar.heli.program.model.InspectionRequest;
import ir.negahdar.heli.program.model.InspectionUpdateRequest;
import ir.negahdar.heli.directive.model.ModificationDto;
import ir.negahdar.heli.program.model.ProgramDto;
import ir.negahdar.heli.program.model.ProgramRequest;
import ir.negahdar.heli.program.model.ProgramStatusRequest;
import java.time.LocalDate;
import java.util.List;

/** Planned-maintenance programme operations: programmes (-16), activity cards,
 *  special inspections (-18) and modifications (-5). */
public interface ProgramService {

    List<ProgramDto> listByAsset(Long assetId);

    /**
     * Create a -16 program from one activity card for one aircraft.
     * Selective by design: no bulk or automatic conversion. Refuses
     * when the aircraft already has a program from the same card.
     */
    ProgramDto createProgram(ProgramRequest request);

    /** Change a program's status (the UI toggles ACTIVE <-> SUSPENDED). */
    ProgramDto updateProgramStatus(Long id, ProgramStatusRequest request);

    List<ActivityCardDto> listActivityCards(String ataChapter);

    ActivityCardDto createActivityCard(ActivityCardRequest request);

    ActivityCardDto updateActivityCard(Long id, ActivityCardRequest request);

    List<InspectionDto> listInspections(Long assetId);

    /** Create a form -18 inspection manually (CH-04). */
    InspectionDto createInspection(InspectionRequest request);

    /**
     * Edit a form -18 inspection (CH-04/CH-05). Only the reference, the
     * frequency and the last-time / next-due fields can change; the asset,
     * the inspection item, the title, the description and the status never
     * change here. Changing the due time of an inspection whose due has
     * passed needs a non-blank dueChangeAuthorization in the request.
     */
    InspectionDto updateInspection(Long id, InspectionUpdateRequest request);

    /** Delete a form -18 inspection (CH-04). */
    void deleteInspection(Long id);

    /**
     * Complete a form -18 inspection (CH-11): record the actual done
     * hours/date (defaults: the aircraft's current total hours / today)
     * and recompute the next due with InspectionDueCalculator — PMI/PMP
     * advance on the scheduled grid, OCM/OTHER move with the actual
     * completion. A recurring item goes back to ACTIVE; a one-off item
     * (no interval at all) becomes COMPLETED. A transferred or cancelled
     * inspection cannot be completed.
     */
    InspectionDto completeInspection(Long id, InspectionCompleteRequest request);

    List<ModificationDto> listModifications(Long assetId);

    /**
     * Create the -18 recurring-inspection entry a SOF/ASAM directive implies.
     * Idempotent: if an inspection with the same title already exists for
     * the asset, the existing one is returned and nothing is duplicated.
     */
    InspectionDto createInspectionForDirective(Long assetId, String title,
                                               String description, LocalDate nextDueDate);

    /**
     * Create the -5 modification entry an MWO directive implies. Idempotent:
     * if a modification with the same number already exists for the asset,
     * the existing one is returned.
     */
    ModificationDto createModificationForDirective(Long assetId, String modificationNumber,
                                                   String title, String mwoReference);
}
