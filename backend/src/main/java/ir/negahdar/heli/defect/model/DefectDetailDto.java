package ir.negahdar.heli.defect.model;

import ir.negahdar.heli.common.StatusSymbol;
import java.util.List;

/**
 * Full detail of one fault: the -13-1 Fault Information Block plus its
 * -13-2 related actions, -13-3 TI findings and any -14-1 deferral records.
 */
public record DefectDetailDto(
        DefectDto defect,
        List<RelatedActionDto> relatedActions,
        List<TiFindingDto> tiFindings,
        List<DeferredFaultDto> deferrals) {
}
