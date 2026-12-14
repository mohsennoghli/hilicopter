package ir.negahdar.heli.service.flight;

import ir.negahdar.heli.model.flight.EndDayResult;
import ir.negahdar.heli.model.flight.FlightRecordDto;
import ir.negahdar.heli.model.flight.FlightRecordRequest;
import ir.negahdar.heli.model.flight.FlightRecordUpdateRequest;
import java.util.List;

/**
 * Form 12-2408 operations (Phase C, CH-13–CH-18): flight records with
 * crew, the last-record-only edit rule, and Save_EndDay.
 */
public interface FlightRecordService {

    List<FlightRecordDto> listByAsset(Long assetId);

    FlightRecordDto getById(Long id);

    /** Create a flight record with its crew, status OPEN. */
    FlightRecordDto create(FlightRecordRequest request);

    /**
     * Edit a flight record — only when it is the last flight record of
     * its aircraft, and only while it is still OPEN.
     */
    FlightRecordDto update(Long id, FlightRecordUpdateRequest request);

    /**
     * Save_EndDay (CH-17): transfer the day's hours, landings and
     * auto-rotations to form -13 (aircraft totals), run the due-transfer
     * engine, write a FLIGHT logbook entry for the day, and close the
     * record. Refuses a record that is already CLOSED.
     */
    EndDayResult endDay(Long id);
}
