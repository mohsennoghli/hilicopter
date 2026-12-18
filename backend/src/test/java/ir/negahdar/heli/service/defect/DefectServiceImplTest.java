package ir.negahdar.heli.service.defect;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import ir.negahdar.heli.model.asset.Asset;
import ir.negahdar.heli.model.defect.CarryForwardRequest;
import ir.negahdar.heli.model.defect.Defect;
import ir.negahdar.heli.model.defect.DefectDto;
import ir.negahdar.heli.model.defect.DefectRequest;
import ir.negahdar.heli.model.defect.DefectSourceType;
import ir.negahdar.heli.model.defect.DefectStatus;
import ir.negahdar.heli.model.defect.DefectSymbolHistory;
import ir.negahdar.heli.model.defect.DefectSymbolHistoryDto;
import ir.negahdar.heli.model.defect.Form13Record;
import ir.negahdar.heli.model.defect.Form13Status;
import ir.negahdar.heli.model.defect.RecurringDefect;
import ir.negahdar.heli.model.defect.StatusSymbol;
import ir.negahdar.heli.model.defect.SymbolAssignmentRequest;
import ir.negahdar.heli.model.defect.SymbolEventSource;
import ir.negahdar.heli.model.defect.SymbolEventType;
import ir.negahdar.heli.model.workorder.WorkOrder;
import ir.negahdar.heli.model.workorder.WorkOrderStatus;
import ir.negahdar.heli.repository.defect.DefectRepository;
import ir.negahdar.heli.repository.defect.DefectSymbolHistoryRepository;
import ir.negahdar.heli.repository.defect.DeferredFaultRepository;
import ir.negahdar.heli.repository.defect.Form13RecordRepository;
import ir.negahdar.heli.repository.defect.RecurringDefectRepository;
import ir.negahdar.heli.repository.defect.RelatedActionRepository;
import ir.negahdar.heli.repository.defect.TiFindingRepository;
import ir.negahdar.heli.service.asset.AssetService;
import ir.negahdar.heli.service.component.ComponentService;
import ir.negahdar.heli.service.defect.impl.DefectServiceImpl;
import ir.negahdar.heli.service.workorder.WorkOrderService;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

/**
 * Form 13 stage 1: symbol history on create/assign/carry-forward, full
 * preservation of an unresolved grounding Red X fault (with its open
 * work order) on carry-forward, and the disabled same-title automatic
 * transfer to form -14.
 */
class DefectServiceImplTest {

    private DefectRepository defectRepository;
    private DefectSymbolHistoryRepository symbolHistoryRepository;
    private RecurringDefectRepository recurringDefectRepository;
    private DeferredFaultRepository deferredFaultRepository;
    private Form13RecordRepository form13RecordRepository;
    private AssetService assetService;
    private ComponentService componentService;
    private DefectServiceImpl service;

    private final AtomicLong defectIds = new AtomicLong(100);

    @BeforeEach
    void setUp() {
        defectRepository = mock(DefectRepository.class);
        symbolHistoryRepository = mock(DefectSymbolHistoryRepository.class);
        recurringDefectRepository = mock(RecurringDefectRepository.class);
        deferredFaultRepository = mock(DeferredFaultRepository.class);
        form13RecordRepository = mock(Form13RecordRepository.class);
        assetService = mock(AssetService.class);
        componentService = mock(ComponentService.class);

        service = new DefectServiceImpl(defectRepository, symbolHistoryRepository,
                recurringDefectRepository, mock(RelatedActionRepository.class),
                mock(TiFindingRepository.class), deferredFaultRepository,
                form13RecordRepository, assetService, componentService,
                mock(WorkOrderService.class));

        when(defectRepository.save(any(Defect.class))).thenAnswer(invocation -> {
            Defect defect = invocation.getArgument(0);
            if (defect.getId() == null) {
                defect.setId(defectIds.incrementAndGet());
            }
            return defect;
        });
        when(symbolHistoryRepository.save(any(DefectSymbolHistory.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        when(recurringDefectRepository.save(any(RecurringDefect.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        when(form13RecordRepository.save(any(Form13Record.class))).thenAnswer(invocation -> {
            Form13Record record = invocation.getArgument(0);
            if (record.getId() == null) {
                record.setId(900L);
            }
            return record;
        });
        when(form13RecordRepository.findFirstByAssetIdAndStatusOrderByIdDesc(anyLong(), eq(Form13Status.OPEN)))
                .thenReturn(Optional.empty());
    }

    private Asset asset() {
        Asset asset = new Asset();
        asset.setId(1L);
        asset.setCode("HELI-001");
        return asset;
    }

    private DefectRequest request(StatusSymbol symbol, DefectSourceType sourceType) {
        return new DefectRequest(1L, null, "Hydraulic leak", "Leak at pump", "29",
                symbol, DefectStatus.OPEN, "Reporter A", null, null,
                LocalDate.of(2026, 12, 18), null,
                null, null, null, null, null, null, null, null, null,
                sourceType, sourceType == null ? null : 42L,
                symbol == StatusSymbol.X);
    }

    private DefectSymbolHistory capturedHistory() {
        ArgumentCaptor<DefectSymbolHistory> captor =
                ArgumentCaptor.forClass(DefectSymbolHistory.class);
        verify(symbolHistoryRepository).save(captor.capture());
        return captor.getValue();
    }

    @Test
    void createRecordsInitialSymbolHistory() {
        when(assetService.findById(1L)).thenReturn(asset());
        when(defectRepository.countByAssetIdAndTitleAndAtaChapter(1L, "Hydraulic leak", "29"))
                .thenReturn(1L);
        when(recurringDefectRepository.findByAssetIdAndAtaChapterAndFailureMode(1L, "29", "Hydraulic leak"))
                .thenReturn(Optional.empty());

        service.create(request(StatusSymbol.DASH, null));

        DefectSymbolHistory history = capturedHistory();
        assertEquals(SymbolEventType.INITIAL, history.getEventType());
        assertNull(history.getFromSymbol());
        assertEquals(StatusSymbol.DASH, history.getToSymbol());
        assertEquals("Reporter A", history.getActorName());
        assertEquals("REPORTER", history.getActorRole());
        assertEquals(SymbolEventSource.MANUAL_REPORT, history.getSource());
        assertNull(history.getActorUserId());
    }

    @Test
    void createFromDueEngineMarksHistorySource() {
        when(assetService.findById(1L)).thenReturn(asset());
        when(defectRepository.countByAssetIdAndTitleAndAtaChapter(1L, "Hydraulic leak", "29"))
                .thenReturn(1L);
        when(recurringDefectRepository.findByAssetIdAndAtaChapterAndFailureMode(1L, "29", "Hydraulic leak"))
                .thenReturn(Optional.empty());

        service.create(request(StatusSymbol.X, DefectSourceType.INSPECTION));

        DefectSymbolHistory history = capturedHistory();
        assertEquals(SymbolEventType.INITIAL, history.getEventType());
        assertEquals(StatusSymbol.X, history.getToSymbol());
        assertEquals(SymbolEventSource.DUE_ENGINE, history.getSource());
        assertEquals("SYSTEM", history.getActorRole());
    }

    @Test
    void thirdSameTitleOccurrenceIsNotAutoTransferredToFourteen() {
        when(assetService.findById(1L)).thenReturn(asset());
        when(defectRepository.countByAssetIdAndTitleAndAtaChapter(1L, "Hydraulic leak", "29"))
                .thenReturn(3L);
        when(recurringDefectRepository.findByAssetIdAndAtaChapterAndFailureMode(1L, "29", "Hydraulic leak"))
                .thenReturn(Optional.empty());

        DefectDto created = service.create(request(StatusSymbol.DASH, null));

        // Reporting still flags it recurring, but nothing moves to -14.
        assertEquals(DefectStatus.OPEN, created.status());
        verify(deferredFaultRepository, never()).save(any());
        ArgumentCaptor<RecurringDefect> captor = ArgumentCaptor.forClass(RecurringDefect.class);
        verify(recurringDefectRepository).save(captor.capture());
        assertTrue(captor.getValue().getRecurring());
        assertEquals(3, captor.getValue().getOccurrenceCount());
    }

    @Test
    void assignSymbolRecordsHistoryWithPreviousSymbol() {
        Defect defect = new Defect();
        defect.setId(7L);
        defect.setAsset(asset());
        defect.setTitle("Hydraulic leak");
        defect.setAtaChapter("29");
        defect.setStatusSymbol(StatusSymbol.DASH);
        defect.setStatus(DefectStatus.OPEN);
        defect.setReportedDate(LocalDate.of(2026, 12, 18));
        defect.setCreatedAt(LocalDateTime.now());
        when(defectRepository.findById(7L)).thenReturn(Optional.of(defect));

        service.assignSymbol(7L, new SymbolAssignmentRequest(
                StatusSymbol.X, "TI-55", LocalDate.of(2026, 12, 18)));

        assertEquals(StatusSymbol.X, defect.getStatusSymbol());
        assertEquals("TI-55", defect.getSymbolAssignedBy());
        DefectSymbolHistory history = capturedHistory();
        assertEquals(SymbolEventType.ASSIGN, history.getEventType());
        assertEquals(StatusSymbol.DASH, history.getFromSymbol());
        assertEquals(StatusSymbol.X, history.getToSymbol());
        assertEquals("TI-55", history.getActorName());
        assertEquals("TECHNICAL_INSPECTOR", history.getActorRole());
        assertEquals(SymbolEventSource.TECHNICAL_INSPECTOR, history.getSource());
    }

    @Test
    void carryForwardPreservesGroundingRedXAndOpenWorkOrder() {
        WorkOrder workOrder = new WorkOrder();
        workOrder.setId(31L);
        workOrder.setWoNumber("WO-0031");
        workOrder.setStatus(WorkOrderStatus.IN_PROGRESS);

        Defect source = new Defect();
        source.setId(7L);
        source.setAsset(asset());
        source.setTitle("Main gearbox chip");
        source.setDescription("Chip light, metal particles on plug");
        source.setAtaChapter("63");
        source.setStatusSymbol(StatusSymbol.X);
        source.setGrounding(true);
        source.setStatus(DefectStatus.IN_PROGRESS);
        source.setWorkOrder(workOrder);
        source.setSymbolAssignedBy("TI-55");
        source.setSymbolAssignedDate(LocalDate.of(2026, 12, 17));
        source.setDelayReason("Awaiting borescope");
        source.setReportedDate(LocalDate.of(2026, 12, 17));
        source.setCreatedAt(LocalDateTime.now());
        when(defectRepository.findById(7L)).thenReturn(Optional.of(source));

        DefectDto carried = service.carryForwardDefect(7L,
                new CarryForwardRequest("Still unresolved", LocalDate.of(2026, 12, 18)));

        // The unresolved grounding fault carries forward in full: same
        // symbol, still grounding, same description/limitation, same
        // open work order, still in progress — never auto-corrected
        // and never auto-downgraded.
        assertEquals(StatusSymbol.X, carried.statusSymbol());
        assertEquals(Boolean.TRUE, carried.grounding());
        assertEquals("Chip light, metal particles on plug", carried.description());
        assertEquals(31L, carried.workOrderId());
        assertEquals(DefectStatus.IN_PROGRESS, carried.status());
        assertEquals("TI-55", carried.symbolAssignedBy());
        assertEquals(DefectStatus.CARRIED_FORWARD, source.getStatus());

        DefectSymbolHistory history = capturedHistory();
        assertEquals(SymbolEventType.CARRY_FORWARD, history.getEventType());
        assertEquals(StatusSymbol.X, history.getFromSymbol());
        assertEquals(StatusSymbol.X, history.getToSymbol());
        assertEquals(SymbolEventSource.CARRY_FORWARD, history.getSource());
        assertEquals(7L, history.getSourceDefectId());
        assertEquals(carried.id(), history.getDefect().getId());
    }

    @Test
    void listSymbolHistoryReturnsTimeline() {
        Defect defect = new Defect();
        defect.setId(7L);
        when(defectRepository.findById(7L)).thenReturn(Optional.of(defect));

        DefectSymbolHistory initial = new DefectSymbolHistory();
        initial.setId(1L);
        initial.setDefect(defect);
        initial.setEventType(SymbolEventType.INITIAL);
        initial.setToSymbol(StatusSymbol.DASH);
        initial.setSource(SymbolEventSource.DATA_MIGRATION);
        initial.setCreatedAt(LocalDateTime.of(2026, 12, 18, 10, 0));
        when(symbolHistoryRepository.findByDefectIdOrderByCreatedAtAscIdAsc(7L))
                .thenReturn(List.of(initial));

        List<DefectSymbolHistoryDto> timeline = service.listSymbolHistory(7L);

        assertEquals(1, timeline.size());
        assertEquals(SymbolEventType.INITIAL, timeline.get(0).eventType());
        assertEquals(SymbolEventSource.DATA_MIGRATION, timeline.get(0).source());
        assertEquals(StatusSymbol.DASH, timeline.get(0).toSymbol());
    }
}
