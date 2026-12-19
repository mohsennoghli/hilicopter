package ir.negahdar.heli.service.asset.impl;

import ir.negahdar.heli.exception.common.InvalidStateException;
import ir.negahdar.heli.exception.common.ResourceNotFoundException;
import ir.negahdar.heli.model.defect.DefectStatus;
import ir.negahdar.heli.repository.defect.DefectRepository;
import ir.negahdar.heli.service.defect.DefectService;
import ir.negahdar.heli.model.component.Assembly;
import ir.negahdar.heli.model.component.AssemblyDto;
import ir.negahdar.heli.model.asset.Asset;
import ir.negahdar.heli.model.asset.AssetDetailDto;
import ir.negahdar.heli.model.asset.AssetDto;
import ir.negahdar.heli.model.asset.AssetRequest;
import ir.negahdar.heli.model.asset.AssetUpdateRequest;
import ir.negahdar.heli.model.asset.AssetStatus;
import ir.negahdar.heli.model.asset.HistoricalRecordDto;
import ir.negahdar.heli.model.asset.LogbookEntry;
import ir.negahdar.heli.model.asset.LogbookEntryDto;
import ir.negahdar.heli.model.asset.LogbookEntryType;
import ir.negahdar.heli.model.asset.UnitItemImportError;
import ir.negahdar.heli.model.asset.UnitItemImportResult;
import ir.negahdar.heli.repository.component.AssemblyRepository;
import ir.negahdar.heli.repository.asset.AssetRepository;
import ir.negahdar.heli.repository.asset.HistoricalRecordRepository;
import ir.negahdar.heli.repository.asset.LogbookEntryRepository;
import ir.negahdar.heli.service.asset.AssetService;
import ir.negahdar.heli.service.asset.EngineService;
import ir.negahdar.heli.service.reference.AircraftTypeService;
import ir.negahdar.heli.model.program.Inspection;
import ir.negahdar.heli.model.program.InspectionStatus;
import ir.negahdar.heli.model.program.Program;
import ir.negahdar.heli.model.program.ProgramStatus;
import ir.negahdar.heli.repository.program.InspectionRepository;
import ir.negahdar.heli.repository.program.ProgramRepository;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionTemplate;

@Service
@Transactional(readOnly = true)
public class AssetServiceImpl implements AssetService {

    private final AssetRepository assetRepository;
    private final LogbookEntryRepository logbookEntryRepository;
    private final HistoricalRecordRepository historicalRecordRepository;
    // Deliberate, read-only cross-module query: the unit-item list shows the
    // open-defect count per asset. It stays a repository read (not a
    // DefectService call) so the core unititem module never depends on the
    // defect process module — the dependency direction stays one-way
    // (processes depend on the core, never the reverse).
    private final DefectRepository defectRepository;
    private final AssemblyRepository assemblyRepository;
    // Engines are part of the unit-item core (same module), so creating an
    // asset also creates its engines (CC-02): engine 1 always, engine 2
    // for twin-engine types.
    private final EngineService engineService;
    // The type of a new helicopter is picked from the central aircraft
    // types registry; a type that is not defined there is rejected.
    private final AircraftTypeService aircraftTypeService;
    private final ProgramRepository programRepository;
    private final InspectionRepository inspectionRepository;
    // One transaction per imported row (PROPAGATION_REQUIRES_NEW): a failed
    // row rolls back only itself, never the rows already imported. The
    // class-level @Transactional(readOnly = true) does not reach the row
    // writes — each row runs in its own fresh read-write transaction.
    private final TransactionTemplate rowTransaction;

    public AssetServiceImpl(AssetRepository assetRepository,
                             LogbookEntryRepository logbookEntryRepository,
                             HistoricalRecordRepository historicalRecordRepository,
                             DefectRepository defectRepository,
                             AssemblyRepository assemblyRepository,
                             EngineService engineService,
                             AircraftTypeService aircraftTypeService,
                             ProgramRepository programRepository,
                             InspectionRepository inspectionRepository,
                             PlatformTransactionManager transactionManager) {
        this.assetRepository = assetRepository;
        this.logbookEntryRepository = logbookEntryRepository;
        this.historicalRecordRepository = historicalRecordRepository;
        this.defectRepository = defectRepository;
        this.assemblyRepository = assemblyRepository;
        this.engineService = engineService;
        this.aircraftTypeService = aircraftTypeService;
        this.programRepository = programRepository;
        this.inspectionRepository = inspectionRepository;
        this.rowTransaction = new TransactionTemplate(transactionManager);
        this.rowTransaction.setPropagationBehavior(TransactionDefinition.PROPAGATION_REQUIRES_NEW);
    }

    // Unit-item list: every asset is one unit item, identified by its unique code.
    @Override
    @Transactional
    public AssetDto create(AssetRequest request) {
        if (assetRepository.findByCode(request.code()).isPresent()) {
            throw new InvalidStateException("Asset code already exists: " + request.code());
        }
        if (assetRepository.findBySerialNumber(request.serialNumber()).isPresent()) {
            throw new InvalidStateException("Serial number already exists: " + request.serialNumber());
        }
        // Central registry: the type must be defined once in the
        // aircraft types form (with its Modreska code); a helicopter
        // cannot be registered under a type that does not exist there.
        String typeName = aircraftTypeService.requireRegisteredTypeName(request.type());
        Asset asset = new Asset();
        asset.setCode(request.code());
        asset.setName(request.name());
        asset.setType(typeName);
        asset.setSerialNumber(request.serialNumber());
        asset.setRegistration(request.registration());
        asset.setLocation(request.location());
        asset.setStatus(request.status() == null ? AssetStatus.AIRWORTHY : request.status());
        asset.setTotalHours(request.totalHours() == null ? BigDecimal.ZERO : request.totalHours());
        int cycles = request.totalCycles() == null ? 0 : request.totalCycles();
        asset.setTotalCycles(cycles);
        // Landings track cycles: a new asset has made as many landings as cycles.
        asset.setTotalLandings(cycles);
        // Next maintenance due is not entered by hand: it is derived from
        // the asset's -16 programs and -18 inspections (earliest due date).
        asset.setNextMaintenanceDue(null);
        asset.setCreatedAt(LocalDateTime.now());
        Asset saved = assetRepository.save(asset);
        // CC-02: a new asset gets its engines at once (engine 1 always,
        // engine 2 for twin-engine types), so the detail page and the
        // inspection/flight forms can rely on the engines list.
        engineService.createEnginesForAsset(saved);
        return toDto(saved);
    }

    @Override
    @Transactional
    public AssetDto update(Long id, AssetUpdateRequest request) {
        Asset asset = findById(id);
        assetRepository.findBySerialNumber(request.serialNumber())
                .filter(other -> !other.getId().equals(id))
                .ifPresent(other -> {
                    throw new InvalidStateException(
                            "Serial number already exists: " + request.serialNumber());
                });
        asset.setName(request.name());
        asset.setSerialNumber(request.serialNumber());
        asset.setRegistration(request.registration());
        asset.setLocation(request.location());
        if (request.status() != null) {
            asset.setStatus(request.status());
        }
        return toDto(assetRepository.save(asset));
    }

    // Excel import (POST /api/unit-items/import). Expected columns, first
    // row is the header (matched case-insensitively, surrounding spaces
    // ignored): code, name, type, serial (required); registration, location,
    // status, totalHours, totalCycles, nextMaintenanceDue (optional). "serialNumber"
    // is accepted as an alias of "serial". Status values are the AssetStatus
    // names (AIRWORTHY, GROUNDED, IN_MAINTENANCE, RETIRED); blank means
    // AIRWORTHY. nextMaintenanceDue is yyyy-MM-dd or an Excel date cell.
    // Transaction choice: ONE transaction per row (rowTransaction,
    // REQUIRES_NEW). Each row is validated first and then created through
    // create(), so the same rules apply as POST /api/unit-items — code and
    // serial number unique. A duplicate or invalid row becomes one error
    // entry (Excel row number + reason) and never fails the import or
    // rolls back the rows already imported.
    @Override
    public UnitItemImportResult importFromExcel(InputStream input) throws IOException {
        List<UnitItemImportError> errors = new ArrayList<>();
        int totalRows = 0;
        int importedCount = 0;
        try (Workbook workbook = WorkbookFactory.create(input)) {
            Sheet sheet = workbook.getNumberOfSheets() == 0 ? null : workbook.getSheetAt(0);
            if (sheet == null) {
                throw new IllegalArgumentException("The workbook has no sheets.");
            }
            Row headerRow = sheet.getRow(0);
            if (headerRow == null) {
                throw new IllegalArgumentException(
                        "The workbook is empty: the first row must list the column headers.");
            }
            Map<String, Integer> columns = headerColumns(headerRow);
            for (String required : List.of("code", "name", "type", "serial")) {
                if (!columns.containsKey(required)) {
                    throw new IllegalArgumentException("Missing required column header: " + required);
                }
            }
            DataFormatter formatter = new DataFormatter();
            for (int r = 1; r <= sheet.getLastRowNum(); r++) {
                Row row = sheet.getRow(r);
                if (row == null || isBlankRow(row, formatter)) {
                    continue;
                }
                totalRows++;
                int excelRow = r + 1;
                AssetRequest request = parseImportRow(row, columns, formatter, errors, excelRow);
                if (request == null) {
                    continue;
                }
                Boolean created = rowTransaction.execute(status -> {
                    try {
                        create(request);
                        return Boolean.TRUE;
                    } catch (InvalidStateException e) {
                        errors.add(new UnitItemImportError(excelRow, e.getMessage()));
                        return Boolean.FALSE;
                    }
                });
                if (Boolean.TRUE.equals(created)) {
                    importedCount++;
                }
            }
        } catch (IOException e) {
            throw new IllegalArgumentException("The uploaded file is not a valid .xlsx workbook.");
        }
        return new UnitItemImportResult(totalRows, importedCount, errors);
    }

    private Map<String, Integer> headerColumns(Row headerRow) {
        DataFormatter formatter = new DataFormatter();
        Map<String, Integer> columns = new HashMap<>();
        for (Cell cell : headerRow) {
            String header = formatter.formatCellValue(cell).trim().toLowerCase();
            if (header.isEmpty() || columns.containsKey(header)) {
                continue;
            }
            columns.put(header, cell.getColumnIndex());
        }
        if (!columns.containsKey("serial") && columns.containsKey("serialnumber")) {
            columns.put("serial", columns.get("serialnumber"));
        }
        return columns;
    }

    private boolean isBlankRow(Row row, DataFormatter formatter) {
        for (Cell cell : row) {
            if (!formatter.formatCellValue(cell).isBlank()) {
                return false;
            }
        }
        return true;
    }

    private String textCell(Row row, Map<String, Integer> columns, String name) {
        Integer index = columns.get(name);
        if (index == null) {
            return "";
        }
        Cell cell = row.getCell(index);
        if (cell == null) {
            return "";
        }
        return new DataFormatter().formatCellValue(cell).trim();
    }

    /** Validate one data row; returns null (and records the error) when invalid. */
    private AssetRequest parseImportRow(Row row, Map<String, Integer> columns,
                                        DataFormatter formatter, List<UnitItemImportError> errors,
                                        int excelRow) {
        String code = textCell(row, columns, "code");
        String name = textCell(row, columns, "name");
        String type = textCell(row, columns, "type");
        String serial = textCell(row, columns, "serial");
        String registration = textCell(row, columns, "registration");
        String location = textCell(row, columns, "location");
        if (code.isBlank()) {
            errors.add(new UnitItemImportError(excelRow, "Code is required."));
            return null;
        }
        if (name.isBlank()) {
            errors.add(new UnitItemImportError(excelRow, "Name is required."));
            return null;
        }
        if (type.isBlank()) {
            errors.add(new UnitItemImportError(excelRow, "Type is required."));
            return null;
        }
        if (serial.isBlank()) {
            errors.add(new UnitItemImportError(excelRow, "Serial is required."));
            return null;
        }
        if (code.length() > 50) {
            errors.add(new UnitItemImportError(excelRow, "Code is longer than 50 characters."));
            return null;
        }
        if (name.length() > 200) {
            errors.add(new UnitItemImportError(excelRow, "Name is longer than 200 characters."));
            return null;
        }
        if (type.length() > 100) {
            errors.add(new UnitItemImportError(excelRow, "Type is longer than 100 characters."));
            return null;
        }
        if (serial.length() > 100) {
            errors.add(new UnitItemImportError(excelRow, "Serial is longer than 100 characters."));
            return null;
        }
        if (registration.length() > 20) {
            errors.add(new UnitItemImportError(excelRow, "Registration is longer than 20 characters."));
            return null;
        }
        if (location.length() > 100) {
            errors.add(new UnitItemImportError(excelRow, "Location is longer than 100 characters."));
            return null;
        }
        AssetStatus status = null;
        String statusText = textCell(row, columns, "status");
        if (!statusText.isBlank()) {
            try {
                status = AssetStatus.valueOf(statusText.toUpperCase());
            } catch (IllegalArgumentException e) {
                errors.add(new UnitItemImportError(excelRow,
                        "Unknown status '" + statusText + "'. Expected one of: "
                                + "AIRWORTHY, GROUNDED, IN_MAINTENANCE, RETIRED."));
                return null;
            }
        }
        BigDecimal totalHours = parseDecimalCell(row, columns, "totalhours", formatter, errors, excelRow);
        if (totalHours == null && hasImportError(errors, excelRow)) {
            return null;
        }
        Integer totalCycles = parseIntegerCell(row, columns, "totalcycles", formatter, errors, excelRow);
        if (totalCycles == null && hasImportError(errors, excelRow)) {
            return null;
        }
        LocalDate nextMaintenanceDue = parseDateCell(row, columns, "nextmaintenancedue",
                formatter, errors, excelRow);
        if (nextMaintenanceDue == null && hasImportError(errors, excelRow)) {
            return null;
        }
        return new AssetRequest(code, name, type, serial,
                registration.isBlank() ? null : registration,
                location.isBlank() ? null : location,
                status, totalHours, totalCycles, nextMaintenanceDue);
    }

    private boolean hasImportError(List<UnitItemImportError> errors, int excelRow) {
        return !errors.isEmpty() && errors.get(errors.size() - 1).rowNumber() == excelRow;
    }

    private BigDecimal parseDecimalCell(Row row, Map<String, Integer> columns, String name,
                                        DataFormatter formatter, List<UnitItemImportError> errors,
                                        int excelRow) {
        Cell cell = cellOf(row, columns, name);
        if (cell == null || formatter.formatCellValue(cell).isBlank()) {
            return null;
        }
        BigDecimal value;
        if (cell.getCellType() == CellType.NUMERIC) {
            value = BigDecimal.valueOf(cell.getNumericCellValue());
        } else {
            try {
                value = new BigDecimal(formatter.formatCellValue(cell).trim());
            } catch (NumberFormatException e) {
                errors.add(new UnitItemImportError(excelRow, "Column '" + name + "' is not a number."));
                return null;
            }
        }
        if (value.compareTo(BigDecimal.ZERO) < 0) {
            errors.add(new UnitItemImportError(excelRow, "Column '" + name + "' must not be negative."));
            return null;
        }
        return value;
    }

    private Integer parseIntegerCell(Row row, Map<String, Integer> columns, String name,
                                     DataFormatter formatter, List<UnitItemImportError> errors,
                                     int excelRow) {
        Cell cell = cellOf(row, columns, name);
        if (cell == null || formatter.formatCellValue(cell).isBlank()) {
            return null;
        }
        if (cell.getCellType() == CellType.NUMERIC) {
            double numeric = cell.getNumericCellValue();
            if (numeric != Math.floor(numeric)) {
                errors.add(new UnitItemImportError(excelRow, "Column '" + name + "' must be a whole number."));
                return null;
            }
            if (numeric < 0) {
                errors.add(new UnitItemImportError(excelRow, "Column '" + name + "' must not be negative."));
                return null;
            }
            return (int) numeric;
        }
        try {
            int value = Integer.parseInt(formatter.formatCellValue(cell).trim());
            if (value < 0) {
                errors.add(new UnitItemImportError(excelRow, "Column '" + name + "' must not be negative."));
                return null;
            }
            return value;
        } catch (NumberFormatException e) {
            errors.add(new UnitItemImportError(excelRow, "Column '" + name + "' is not a whole number."));
            return null;
        }
    }

    private LocalDate parseDateCell(Row row, Map<String, Integer> columns, String name,
                                    DataFormatter formatter, List<UnitItemImportError> errors,
                                    int excelRow) {
        Cell cell = cellOf(row, columns, name);
        if (cell == null || formatter.formatCellValue(cell).isBlank()) {
            return null;
        }
        if (cell.getCellType() == CellType.NUMERIC && DateUtil.isCellDateFormatted(cell)) {
            return cell.getLocalDateTimeCellValue().toLocalDate();
        }
        try {
            return LocalDate.parse(formatter.formatCellValue(cell).trim(), DateTimeFormatter.ISO_LOCAL_DATE);
        } catch (DateTimeParseException e) {
            errors.add(new UnitItemImportError(excelRow,
                    "Column '" + name + "' is not a date (expected yyyy-MM-dd)."));
            return null;
        }
    }

    private Cell cellOf(Row row, Map<String, Integer> columns, String name) {
        Integer index = columns.get(name);
        return index == null ? null : row.getCell(index);
    }

    @Override
    public List<AssetDto> listAll() {
        return assetRepository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public List<AssetDto> search(String q) {
        if (q == null || q.isBlank()) {
            return listAll();
        }
        String query = q.trim();
        List<Asset> found = assetRepository.findByCode(query)
                .map(List::of)
                .orElseGet(() -> assetRepository.findBySerialNumber(query)
                        .map(List::of)
                        .orElseGet(() -> assetRepository.findByTypeContainingIgnoreCase(query)));
        return found.stream().map(this::toDto).toList();
    }

    @Override
    public AssetDto getById(Long id) {
        return toDto(findById(id));
    }

    @Override
    public AssetDetailDto getDetailById(Long id) {
        Asset h = findById(id);
        return new AssetDetailDto(h.getId(), h.getCode(), h.getName(), h.getType(), h.getSerialNumber(),
                h.getRegistration(), h.getLocation(), h.getStatus(), h.getTotalHours(), h.getTotalCycles(),
                h.getTotalLandings(), nextDue(h), openDefectCount(h.getId()),
                assemblyTree(h.getId()));
    }

    // Assembly configuration tree: roots are assemblies with no parent.
    private List<AssemblyDto> assemblyTree(Long assetId) {
        List<Assembly> all = assemblyRepository.findByAssetId(assetId);
        Map<Long, List<AssemblyDto>> byParent = new HashMap<>();
        List<AssemblyDto> roots = new ArrayList<>();
        Map<Long, AssemblyDto> byId = new HashMap<>();
        for (Assembly a : all) {
            AssemblyDto dto = new AssemblyDto(a.getId(), a.getName(), a.getAssemblyType(),
                    a.getPosition(), a.getCode(), new ArrayList<>());
            byId.put(a.getId(), dto);
        }
        for (Assembly a : all) {
            AssemblyDto dto = byId.get(a.getId());
            if (a.getParentAssembly() == null) {
                roots.add(dto);
            } else {
                byParent.computeIfAbsent(a.getParentAssembly().getId(), k -> new ArrayList<>()).add(dto);
            }
        }
        for (AssemblyDto dto : byId.values()) {
            dto.children().addAll(byParent.getOrDefault(dto.id(), List.of()));
        }
        return roots;
    }

    private long openDefectCount(Long assetId) {
        return defectRepository.countByAssetIdAndStatus(assetId, DefectStatus.OPEN);
    }

    @Override
    public Asset findById(Long id) {
        return assetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Asset not found: " + id));
    }

    @Override
    @Transactional
    public AssetDto addFlightTime(Long assetId, BigDecimal flightHours, int landings) {
        Asset asset = findById(assetId);
        BigDecimal hours = flightHours == null ? BigDecimal.ZERO : flightHours;
        asset.setTotalHours(asset.getTotalHours().add(hours));
        asset.setTotalLandings(asset.getTotalLandings() + landings);
        asset.setTotalCycles(asset.getTotalCycles() + landings);
        return toDto(assetRepository.save(asset));
    }

    @Override
    @Transactional
    public LogbookEntryDto addLogbookEntry(Long assetId, LocalDate entryDate, LogbookEntryType entryType,
                                           String description, BigDecimal flightHours, Integer flightCycles) {
        Asset asset = findById(assetId);
        LogbookEntry entry = new LogbookEntry();
        entry.setAsset(asset);
        entry.setEntryDate(entryDate == null ? LocalDate.now() : entryDate);
        entry.setEntryType(entryType);
        entry.setDescription(description);
        entry.setFlightHours(flightHours);
        entry.setFlightCycles(flightCycles);
        entry.setCreatedAt(LocalDateTime.now());
        entry = logbookEntryRepository.save(entry);
        return new LogbookEntryDto(entry.getId(), entry.getEntryDate(), entry.getEntryType(),
                entry.getDescription(), entry.getFlightHours(), entry.getFlightCycles(),
                entry.getCrsReference(), entry.getCreatedBy());
    }

    @Override
    public List<LogbookEntryDto> logbook(Long assetId) {
        findById(assetId);
        return logbookEntryRepository.findByAssetIdOrderByEntryDateDesc(assetId).stream()
                .map(e -> new LogbookEntryDto(e.getId(), e.getEntryDate(), e.getEntryType(),
                        e.getDescription(), e.getFlightHours(), e.getFlightCycles(),
                        e.getCrsReference(), e.getCreatedBy()))
                .toList();
    }

    @Override
    public List<HistoricalRecordDto> history(Long assetId) {
        findById(assetId);
        return historicalRecordRepository.findByAssetIdOrderByEventDateDesc(assetId).stream()
                .map(r -> new HistoricalRecordDto(r.getId(),
                        r.getPart() == null ? null : r.getPart().getId(),
                        r.getRecordType(), r.getEventDate(), r.getDescription(),
                        r.getHoursAtEvent(), r.getCyclesAtEvent(), r.getReference()))
                .toList();
    }

    private AssetDto toDto(Asset h) {
        return new AssetDto(h.getId(), h.getCode(), h.getName(), h.getType(), h.getSerialNumber(),
                h.getRegistration(), h.getLocation(), h.getStatus(), h.getTotalHours(), h.getTotalCycles(),
                h.getTotalLandings(), nextDue(h), openDefectCount(h.getId()));
    }

    /**
     * Earliest upcoming maintenance date for the asset: the nearest
     * next-due date among its open -16 programs and -18 inspections.
     * There is no single hand-entered "next maintenance" date on an
     * aircraft — each program/inspection carries its own due date.
     */
    private LocalDate nextDue(Asset h) {
        LocalDate best = null;
        for (Program p : programRepository.findByAssetId(h.getId())) {
            if (p.getStatus() != ProgramStatus.COMPLETED
                    && p.getStatus() != ProgramStatus.SUSPENDED
                    && p.getNextDueDate() != null
                    && (best == null || p.getNextDueDate().isBefore(best))) {
                best = p.getNextDueDate();
            }
        }
        for (Inspection i : inspectionRepository.findByAssetId(h.getId())) {
            if (i.getStatus() != InspectionStatus.COMPLETED
                    && i.getStatus() != InspectionStatus.TRANSFERRED
                    && i.getNextDueDate() != null
                    && (best == null || i.getNextDueDate().isBefore(best))) {
                best = i.getNextDueDate();
            }
        }
        return best;
    }
}
