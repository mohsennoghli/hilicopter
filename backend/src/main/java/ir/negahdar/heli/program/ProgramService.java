package ir.negahdar.heli.program;

import java.util.List;

/** Planned-maintenance programme operations: programmes (-16), activity cards,
 *  special inspections (-18) and modifications (-5). */
public interface ProgramService {

    List<ProgramDto> listByAsset(Long assetId);

    List<ActivityCardDto> listActivityCards(String ataChapter);

    ActivityCardDto createActivityCard(ActivityCardRequest request);

    ActivityCardDto updateActivityCard(Long id, ActivityCardRequest request);

    List<InspectionDto> listInspections(Long assetId);

    List<ModificationDto> listModifications(Long assetId);
}
