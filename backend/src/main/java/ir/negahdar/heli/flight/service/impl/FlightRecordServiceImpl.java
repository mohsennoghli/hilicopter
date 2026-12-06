package ir.negahdar.heli.flight.service.impl;

import ir.negahdar.heli.common.exception.InvalidStateException;
import ir.negahdar.heli.common.exception.ResourceNotFoundException;
import ir.negahdar.heli.flight.model.EndDayResult;
import ir.negahdar.heli.flight.model.FlightCrew;
import ir.negahdar.heli.flight.model.FlightCrewDto;
import ir.negahdar.heli.flight.model.FlightCrewRequest;
import ir.negahdar.heli.flight.model.FlightRecord;
import ir.negahdar.heli.flight.model.FlightRecordDto;
import ir.negahdar.heli.flight.model.FlightRecordRequest;
import ir.negahdar.heli.flight.model.FlightRecordStatus;
import ir.negahdar.heli.flight.model.FlightRecordUpdateRequest;
import ir.negahdar.heli.flight.model.FlightTimeUtil;
import ir.negahdar.heli.flight.repository.FlightCrewRepository;
import ir.negahdar.heli.flight.repository.FlightRecordRepository;
import ir.negahdar.heli.flight.service.FlightRecordService;
import ir.negahdar.heli.program.model.DueTransferResult;
import ir.negahdar.heli.program.service.DueTransferService;
import ir.negahdar.heli.unititem.model.Asset;
import ir.negahdar.heli.unititem.model.AssetDto;
import ir.negahdar.heli.unititem.model.LogbookEntryType;
import ir.negahdar.heli.unititem.service.AssetService;
import ir.negahdar.heli.unititem.service.EngineService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class FlightRecordServiceImpl implements FlightRecordService {

    private final FlightRecordRepository flightRecordRepository;
    private final FlightCrewRepository flightCrewRepository;
    private final AssetService assetService;
    private final DueTransferService dueTransferService;
    private final EngineService engineService;

    public FlightRecordServiceImpl(FlightRecordRepository flightRecordRepository,
                                   FlightCrewRepository flightCrewRepository,
                                   AssetService assetService,
                                   DueTransferService dueTransferService,
                                   EngineService engineService) {
        this.flightRecordRepository = flightRecordRepository;
        this.flightCrewRepository = flightCrewRepository;
        this.assetService = assetService;
        this.dueTransferService = dueTransferService;
        this.engineService = engineService;
    }

    @Override
    public List<FlightRecordDto> listByAsset(Long assetId) {
        assetService.findById(assetId);
        return flightRecordRepository.findByAssetIdOrderByIdDesc(assetId).stream()
                .map(this::toDto).toList();
    }

    @Override
    public FlightRecordDto getById(Long id) {
        return toDto(findRecord(id));
    }

    @Override
    @Transactional
    public FlightRecordDto create(FlightRecordRequest request) {
        Asset asset = assetService.findById(request.assetId());
        FlightRecord record = new FlightRecord();
        record.setAsset(asset);
        record.setFlightDate(request.flightDate() == null ? LocalDate.now() : request.flightDate());
        // Tail number, serial number and model come from the aircraft
        // itself when the request does not give them.
        record.setTailNumber(blankToNull(request.tailNumber()) == null
                ? asset.getCode() : request.tailNumber().trim());
        record.setSerialNumber(blankToNull(request.serialNumber()) == null
                ? asset.getSerialNumber() : request.serialNumber().trim());
        record.setModel(blankToNull(request.model()) == null
                ? asset.getType() : request.model().trim());
        record.setOrganization(blankToNull(request.organization()));
        record.setStation(blankToNull(request.station()));
        applyFlightFields(record, request.flightHours(), request.flightMinutes(),
                request.landings(), request.autoRotations(), request.hotStarts(),
                request.engine1Serial(), request.engine2Serial(),
                request.engine1Hours(), request.engine2Hours());
        record.setStatus(FlightRecordStatus.OPEN);
        record.setCreatedAt(LocalDateTime.now());
        record = flightRecordRepository.save(record);
        saveCrew(record, request.crew());
        return toDto(record);
    }

    @Override
    @Transactional
    public FlightRecordDto update(Long id, FlightRecordUpdateRequest request) {
        FlightRecord record = findRecord(id);
        // CH-16, control 3: a form 12 is editable only while it is the
        // last registered form for the aircraft — a later record exists,
        // the day is history and must not change.
        FlightRecord last = flightRecordRepository
                .findTopByAssetIdOrderByIdDesc(record.getAsset().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Flight record not found: " + id));
        if (!last.getId().equals(id)) {
            throw new InvalidStateException("Only the last flight record of an aircraft can be edited: " + id);
        }
        if (record.getStatus() == FlightRecordStatus.CLOSED) {
            throw new InvalidStateException("A closed flight record (EndDay done) can no longer be edited: " + id
                    + " — its hours were already transferred to form -13.");
        }
        if (request.flightDate() != null) {
            record.setFlightDate(request.flightDate());
        }
        if (request.tailNumber() != null) {
            record.setTailNumber(blankToNull(request.tailNumber()));
        }
        if (request.serialNumber() != null) {
            record.setSerialNumber(blankToNull(request.serialNumber()));
        }
        if (request.model() != null) {
            record.setModel(blankToNull(request.model()));
        }
        if (request.organization() != null) {
            record.setOrganization(blankToNull(request.organization()));
        }
        if (request.station() != null) {
            record.setStation(blankToNull(request.station()));
        }
        applyFlightFields(record, request.flightHours(), request.flightMinutes(),
                request.landings(), request.autoRotations(), request.hotStarts(),
                request.engine1Serial(), request.engine2Serial(),
                request.engine1Hours(), request.engine2Hours());
        record = flightRecordRepository.save(record);
        if (request.crew() != null) {
            flightCrewRepository.deleteByFlightRecordId(id);
            saveCrew(record, request.crew());
        }
        return toDto(record);
    }

    @Override
    @Transactional
    public EndDayResult endDay(Long id) {
        FlightRecord record = findRecord(id);
        if (record.getStatus() == FlightRecordStatus.CLOSED) {
            throw new InvalidStateException("Flight record is already closed (EndDay done): " + id);
        }
        Long assetId = record.getAsset().getId();
        int hours = record.getFlightHours() == null ? 0 : record.getFlightHours();
        int minutes = record.getFlightMinutes() == null ? 0 : record.getFlightMinutes();
        int landings = record.getLandings() == null ? 0 : record.getLandings();
        int autoRotations = record.getAutoRotations() == null ? 0 : record.getAutoRotations();
        int hotStarts = record.getHotStarts() == null ? 0 : record.getHotStarts();
        // (CH-18) minutes become tenths before the transfer to form -13.
        BigDecimal flownHours = FlightTimeUtil.toHours(hours, minutes);
        // (CH-17, step 2) the day's hours, landings and cycles go to the
        // aircraft totals; cycles follow landings, as everywhere else.
        AssetDto updated = assetService.addFlightTime(assetId, flownHours, landings);
        // (CH-17, step 2b / CC-02) the same flown hours go to EACH engine
        // of the aircraft. The flight record's recorded engine1/2_hours
        // are stored-as-reported and are NOT used for this update.
        engineService.addFlightTime(assetId, flownHours);
        // (CH-17, step 3) due inspections/programs become Red X defects
        // at end of day, now that the totals include today's flying.
        DueTransferResult transfer = dueTransferService.runForAsset(assetId);
        // (CH-17, step 4) the day stays visible in the Log Book.
        String summary = "Flight " + record.getFlightDate() + ": " + hours + "h " + minutes + "m"
                + " (" + flownHours + "h), " + landings + " landings, "
                + autoRotations + " auto-rotations, " + hotStarts + " hot starts.";
        assetService.addLogbookEntry(assetId, record.getFlightDate(), LogbookEntryType.FLIGHT,
                summary, flownHours, landings);
        // (CH-17, step 5) close the day. Per-engine hours are updated
        // above (step 2b, CC-02) — the Phase C deferral is done.
        record.setStatus(FlightRecordStatus.CLOSED);
        record = flightRecordRepository.save(record);
        return new EndDayResult(toDto(record), transfer,
                updated.totalHours(), updated.totalLandings(), updated.totalCycles());
    }

    private void applyFlightFields(FlightRecord record, Integer flightHours, Integer flightMinutes,
                                   Integer landings, Integer autoRotations, Integer hotStarts,
                                   String engine1Serial, String engine2Serial,
                                   BigDecimal engine1Hours, BigDecimal engine2Hours) {
        record.setFlightHours(flightHours == null ? 0 : flightHours);
        record.setFlightMinutes(flightMinutes == null ? 0 : flightMinutes);
        record.setLandings(landings == null ? 0 : landings);
        record.setAutoRotations(autoRotations == null ? 0 : autoRotations);
        record.setHotStarts(hotStarts == null ? 0 : hotStarts);
        record.setEngine1Serial(blankToNull(engine1Serial));
        record.setEngine2Serial(blankToNull(engine2Serial));
        record.setEngine1Hours(engine1Hours);
        record.setEngine2Hours(engine2Hours);
    }

    private void saveCrew(FlightRecord record, List<FlightCrewRequest> crew) {
        if (crew == null) {
            return;
        }
        for (FlightCrewRequest request : crew) {
            FlightCrew member = new FlightCrew();
            member.setFlightRecord(record);
            member.setRole(request.role());
            member.setName(request.name().trim());
            member.setCreatedAt(LocalDateTime.now());
            flightCrewRepository.save(member);
        }
    }

    private FlightRecord findRecord(Long id) {
        return flightRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Flight record not found: " + id));
    }

    private FlightRecordDto toDto(FlightRecord record) {
        List<FlightCrewDto> crew = flightCrewRepository.findByFlightRecordId(record.getId()).stream()
                .map(c -> new FlightCrewDto(c.getId(), c.getRole(), c.getName()))
                .toList();
        return FlightRecordDto.from(record, crew);
    }

    private String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
