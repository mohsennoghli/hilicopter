package ir.negahdar.heli.unititem;

import java.util.List;

/** Unit-item (helicopter) operations: list, search, detail, logbook and history views. */
public interface HelicopterService {

    List<HelicopterDto> listAll();

    List<HelicopterDto> search(String q);

    HelicopterDto getById(Long id);

    HelicopterDetailDto getDetailById(Long id);

    Helicopter findById(Long id);

    List<LogbookEntryDto> logbook(Long helicopterId);

    List<HistoricalRecordDto> history(Long helicopterId);
}
