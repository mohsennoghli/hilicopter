package ir.negahdar.heli.program;

import java.util.List;

/** Planned-maintenance programme operations: programmes (-16) and activity cards. */
public interface ProgramService {

    List<ProgramDto> listByAsset(Long assetId);

    List<ActivityCardDto> listActivityCards(String ataChapter);
}
