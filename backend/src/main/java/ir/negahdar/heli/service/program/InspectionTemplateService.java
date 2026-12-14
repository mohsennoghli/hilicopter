package ir.negahdar.heli.service.program;

import ir.negahdar.heli.model.program.Inspection;
import ir.negahdar.heli.model.program.InspectionTemplateDto;
import ir.negahdar.heli.model.program.InspectionTemplateRequest;
import ir.negahdar.heli.model.program.TemplateApplyResult;
import java.util.List;

/** Inspection template operations: CRUD per model, apply to an aircraft. */
public interface InspectionTemplateService {

    List<InspectionTemplateDto> listInspectionTemplates(String helicopterModel);

    InspectionTemplateDto createInspectionTemplate(InspectionTemplateRequest request);

    InspectionTemplateDto updateInspectionTemplate(Long id, InspectionTemplateRequest request);

    void deleteInspectionTemplate(Long id);

    /**
     * Apply one template row to one aircraft (CH-38): creates the matching
     * form -18 inspection from the item plus the template overrides.
     * Idempotent: when the aircraft already has an inspection from the
     * same item, nothing is created and the row counts as skipped.
     */
    TemplateApplyResult applyToAsset(Long templateId, Long assetId);
}
