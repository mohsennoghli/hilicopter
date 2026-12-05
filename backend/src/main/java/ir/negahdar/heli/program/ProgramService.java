package ir.negahdar.heli.program;

import java.util.List;

/** Planned-maintenance programme operations: programmes (-16) and activity cards. */
public interface ProgramService {

    List<ProgramDto> listByHelicopter(Long helicopterId);

    List<ActivityCardDto> listActivityCards(String ataChapter);
}
