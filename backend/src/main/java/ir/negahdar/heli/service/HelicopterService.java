package ir.negahdar.heli.service;

import ir.negahdar.heli.dto.AssemblyDto;
import ir.negahdar.heli.dto.HelicopterDetailDto;
import ir.negahdar.heli.dto.HelicopterDto;
import ir.negahdar.heli.dto.HistoricalRecordDto;
import ir.negahdar.heli.dto.LogbookEntryDto;
import ir.negahdar.heli.exception.ResourceNotFoundException;
import ir.negahdar.heli.model.Assembly;
import ir.negahdar.heli.model.DefectStatus;
import ir.negahdar.heli.model.Helicopter;
import ir.negahdar.heli.repository.AssemblyRepository;
import ir.negahdar.heli.repository.DefectRepository;
import ir.negahdar.heli.repository.HelicopterRepository;
import ir.negahdar.heli.repository.HistoricalRecordRepository;
import ir.negahdar.heli.repository.LogbookEntryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional(readOnly = true)
public class HelicopterService {

    private final HelicopterRepository helicopterRepository;
    private final LogbookEntryRepository logbookEntryRepository;
    private final HistoricalRecordRepository historicalRecordRepository;
    private final DefectRepository defectRepository;
    private final AssemblyRepository assemblyRepository;

    public HelicopterService(HelicopterRepository helicopterRepository,
                             LogbookEntryRepository logbookEntryRepository,
                             HistoricalRecordRepository historicalRecordRepository,
                             DefectRepository defectRepository,
                             AssemblyRepository assemblyRepository) {
        this.helicopterRepository = helicopterRepository;
        this.logbookEntryRepository = logbookEntryRepository;
        this.historicalRecordRepository = historicalRecordRepository;
        this.defectRepository = defectRepository;
        this.assemblyRepository = assemblyRepository;
    }

    // Unit-item list: every helicopter is one unit item, identified by its unique code.
    public List<HelicopterDto> listAll() {
        return helicopterRepository.findAll().stream().map(this::toDto).toList();
    }

    public List<HelicopterDto> search(String q) {
        if (q == null || q.isBlank()) {
            return listAll();
        }
        String query = q.trim();
        List<Helicopter> found = helicopterRepository.findByCode(query)
                .map(List::of)
                .orElseGet(() -> helicopterRepository.findBySerialNumber(query)
                        .map(List::of)
                        .orElseGet(() -> helicopterRepository.findByTypeContainingIgnoreCase(query)));
        return found.stream().map(this::toDto).toList();
    }

    public HelicopterDto getById(Long id) {
        return toDto(findById(id));
    }

    public HelicopterDetailDto getDetailById(Long id) {
        Helicopter h = findById(id);
        return new HelicopterDetailDto(h.getId(), h.getCode(), h.getType(), h.getSerialNumber(),
                h.getRegistration(), h.getStatus(), h.getTotalHours(), h.getTotalCycles(),
                h.getTotalLandings(), h.getNextMaintenanceDue(), openDefectCount(h.getId()),
                assemblyTree(h.getId()));
    }

    // Assembly configuration tree: roots are assemblies with no parent.
    private List<AssemblyDto> assemblyTree(Long helicopterId) {
        List<Assembly> all = assemblyRepository.findByHelicopterId(helicopterId);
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

    private long openDefectCount(Long helicopterId) {
        return defectRepository.countByHelicopterIdAndStatus(helicopterId, DefectStatus.OPEN);
    }

    public Helicopter findById(Long id) {
        return helicopterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Helicopter not found: " + id));
    }

    public List<LogbookEntryDto> logbook(Long helicopterId) {
        findById(helicopterId);
        return logbookEntryRepository.findByHelicopterIdOrderByEntryDateDesc(helicopterId).stream()
                .map(e -> new LogbookEntryDto(e.getId(), e.getEntryDate(), e.getEntryType(),
                        e.getDescription(), e.getFlightHours(), e.getFlightCycles(),
                        e.getCrsReference(), e.getCreatedBy()))
                .toList();
    }

    public List<HistoricalRecordDto> history(Long helicopterId) {
        findById(helicopterId);
        return historicalRecordRepository.findByHelicopterIdOrderByEventDateDesc(helicopterId).stream()
                .map(r -> new HistoricalRecordDto(r.getId(),
                        r.getPart() == null ? null : r.getPart().getId(),
                        r.getRecordType(), r.getEventDate(), r.getDescription(),
                        r.getHoursAtEvent(), r.getCyclesAtEvent(), r.getReference()))
                .toList();
    }

    public HelicopterDto toDto(Helicopter h) {
        return new HelicopterDto(h.getId(), h.getCode(), h.getType(), h.getSerialNumber(),
                h.getRegistration(), h.getStatus(), h.getTotalHours(), h.getTotalCycles(),
                h.getTotalLandings(), h.getNextMaintenanceDue(), openDefectCount(h.getId()));
    }
}
