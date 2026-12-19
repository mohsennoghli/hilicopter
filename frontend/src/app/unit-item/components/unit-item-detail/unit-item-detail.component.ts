import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';

import { Assembly, Engine, HistoryRecord, LogbookEntry, UnitItem, UnitItemDetail } from '../../model/unit-item.model';
import { Defect, DefectRequest, Form13Record, MostSerious, RecurringDefect } from '../../../defect/model/defect.model';
import { TestRecord, WorkOrder } from '../../../work-order/model/work-order.model';
import { ActivityCard, AdSbRecord, Inspection, InspectionCompleteRequest, InspectionItem, InspectionUpdateRequest, MaintenanceProgram, Modification, ProgramRequest, Reference } from '../../../program/model/program.model';
import { DueTransferResult, EndDayResult, FlightRecord, FlightRecordRequest, FlightRecordUpdateRequest } from '../../../flight/model/flight.model';
import { AssemblyRequest, Cannibalization, CannibalizationRequest, CarryForward, LifeExtension, PartCatalogItem, PartItem, PartRequest } from '../../../component/model/component.model';
import { UnitItemService } from '../../service/unit-item.service';
import { DefectService } from '../../../defect/service/defect.service';
import { WorkOrderService } from '../../../work-order/service/work-order.service';
import { ProgramService } from '../../../program/service/program.service';
import { FlightService } from '../../../flight/service/flight.service';
import { ComponentService } from '../../../component/service/component.service';
import { photoForType } from '../../type-photos';
import { LanguageService } from '../../../shared/i18n/language.service';

@Component({
  selector: 'app-unit-item-detail',
  templateUrl: './unit-item-detail.component.html',
  styleUrls: ['./unit-item-detail.component.css']
})
export class UnitItemDetailComponent implements OnInit {
  item: UnitItemDetail | null = null;
  logbook: LogbookEntry[] = [];
  history: HistoryRecord[] = [];
  programs: MaintenanceProgram[] = [];
  inspections: Inspection[] = [];
  references: Reference[] = [];
  inspectionItems: InspectionItem[] = [];
  modifications: Modification[] = [];
  directives: AdSbRecord[] = [];
  activityCards: ActivityCard[] = [];
  mostSerious: MostSerious | null = null;
  parts: PartItem[] = [];
  lifeExtensions: LifeExtension[] = [];
  defectsClosed: Defect[] = [];
  /** OPEN Form -13 records of this aircraft, newest first. An old one
   *  winds down while the newest is active, so there can be two. */
  form13s: Form13Record[] = [];
  /** The Form -13 the multi-defect modal is adding defects to. */
  addDefectsForm13: Form13Record | null = null;
  /** True while the multi-defect entry form is open as a modal dialog. */
  defectsModalOpen = false;
  /** Save error of the multi-defect form; shown inside the modal only. */
  defectsError = '';
  /** One row per defect being added to the Form -13. */
  defectRows: Partial<DefectRequest>[] = [];
  /** Status symbols (DA Pam 95-4), same options as the single-defect form. */
  defectSymbols = [
    { value: 'X', label: 'X — Grounded / No Flight' },
    { value: 'CIRCLED_X', label: 'Circled X — Flight with Restrictions' },
    { value: 'DASH', label: 'Dash — Unknown Status / Inspection Required' },
    { value: 'DIAGONAL', label: 'Diagonal — Known Non-Urgent Defect' }
  ];
  workOrdersOpen: WorkOrder[] = [];
  workOrdersClosed: WorkOrder[] = [];
  recurringDefects: RecurringDefect[] = [];
  carryForwards: CarryForward[] = [];
  cannibalizations: Cannibalization[] = [];
  testRecords: TestRecord[] = [];
  flightRecords: FlightRecord[] = [];
  /** Engines of this aircraft (CC-02): engine 1 always, engine 2 on twin-engine types. */
  engines: Engine[] = [];
  /** One-line outcome of the last inspection completion, shown in the -18 section. */
  inspectionMessage = '';
  /** Visit types for the -18 form (CH-11): PMI / PMP / OCM / OTHER. */
  visitTypes = ['PMI', 'PMP', 'OCM', 'OTHER'];
  /** Last due-transfer outcome for this aircraft (shown after Run Due Check). */
  dueTransferResult: DueTransferResult | null = null;
  /** One-line outcome of the last manual due check / EndDay, shown in its section. */
  dueCheckMessage = '';
  /** One-line outcome of the last "Generate Work Order" on a program row, shown in the -16 section. */
  programMessage = '';
  endDayMessage = '';
  crewRoles = ['PILOT', 'CO_PILOT', 'CREW_CHIEF', 'TROUBLESHOOTER', 'TI', 'PASSENGER'];
  /** True while the new/edit flight record form is open as a modal dialog. */
  flightModalOpen = false;
  /** Save error of the flight record form; shown inside the modal only. */
  flightError = '';
  /** Flight record being edited; null while creating a new one. */
  editingFlightRecord: FlightRecord | null = null;
  flightForm: {
    flightDate: string; flightHours: number | null; flightMinutes: number | null;
    landings: number | null; autoRotations: number | null; hotStarts: number | null;
    organization: string; station: string;
    engine1Serial: string; engine2Serial: string;
    engine1Hours: number | null; engine2Hours: number | null;
    crew: { role: string; name: string }[];
  } = this.emptyFlightForm();
  loading = false;
  error = '';
  partStatuses = ['INSTALLED', 'SERVICEABLE', 'UNSERVICEABLE', 'IN_REPAIR', 'SCRAPPED', 'QUARANTINED'];
  /** True while the new-program form is open as a modal dialog. */
  programModalOpen = false;
  /** Save error of the new-program form; shown inside the modal only. */
  programError = '';
  programForm: Partial<ProgramRequest> = this.emptyProgramForm();
  /** True while the register-part form is open as a modal dialog. */
  partModalOpen = false;
  /** Save error of the register-part form; shown inside the modal only. */
  partError = '';
  partForm: Partial<PartRequest> = this.emptyPartForm();
  /** Parts bank entries of this helicopter's type, for picking a part. */
  partCatalog: PartCatalogItem[] = [];
  /** Chosen bank entry id; null means manual entry. */
  selectedCatalogId: number | null = null;
  /** Id of the part being edited; null while registering a new part. */
  editingPartId: number | null = null;
  /** True while the assembly form is open as a modal dialog. */
  assemblyModalOpen = false;
  /** Save error of the assembly form; shown inside the modal only. */
  assemblyError = '';
  assemblyForm: Partial<AssemblyRequest> = this.emptyAssemblyForm();
  /** Id of the assembly being edited; null while adding a new one. */
  editingAssemblyId: number | null = null;
  assemblyTypes = ['MAJOR_ASSEMBLY', 'SUB_ASSEMBLY'];
  /** All aircraft, for the donor/receiving dropdowns of the new-cannibalization form. */
  allAssets: UnitItem[] = [];
  /** Parts of the chosen donor aircraft, for the part dropdown. */
  donorParts: PartItem[] = [];
  /** True while the new-cannibalization form is open as a modal dialog. */
  cannibalizationModalOpen = false;
  /** Save error of the new-cannibalization form; shown inside the modal only. */
  cannibalizationError = '';
  /** Error of a status transition, shown inside the Cannibalization section. */
  cannibalizationActionError = '';
  cannibalizationForm: Partial<CannibalizationRequest> = this.emptyCannibalizationForm();
  cannibalizationStatuses = ['REQUESTED', 'AUTHORIZED', 'REMOVED', 'INSTALLED', 'COMPLETED', 'CANCELLED'];
  /** Valid next statuses per current cannibalization status; mirrors the backend transition rules. */
  private readonly cannibalizationNextStatuses: { [status: string]: string[] } = {
    REQUESTED: ['AUTHORIZED', 'CANCELLED'],
    AUTHORIZED: ['REMOVED', 'CANCELLED'],
    REMOVED: ['INSTALLED'],
    INSTALLED: ['COMPLETED'],
    COMPLETED: [],
    CANCELLED: []
  };
  /** True while the new/edit inspection form is open as a modal dialog. */
  inspectionModalOpen = false;
  /** Save error of the inspection form; shown inside the modal only. */
  inspectionError = '';
  /** Inspection being edited; null while creating a new one. */
  editingInspection: Inspection | null = null;
  inspectionForm: {
    itemInspectionId: number | null; title: string; description: string;
    referenceCode: string | null;
    intervalHours: number | null; intervalDays: number | null;
    frequencyWeek: number | null; frequencyMonth: number | null; frequencyYear: number | null;
    lastDoneDate: string; nextDueDate: string;
    nextDueHours: number | null; nextDueLanding: number | null;
    engineSerial: string; dueChangeAuthorization: string; dueChangedBy: string;
    visitType: string; pmpIntervalHours: number | null;
  } = this.emptyInspectionForm();
  activeTab: 'logbook' | 'history' = 'logbook';
  /** Which accordion section is open inside the active tab. */
  openSection = 'logbook-entries';

  constructor(private language: LanguageService, private route: ActivatedRoute, private router: Router, private unitItemService: UnitItemService, private defectService: DefectService, private workOrderService: WorkOrderService, private programService: ProgramService, private flightService: FlightService, private componentService: ComponentService) { }

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    // Deep link from the Inspection Records page: open the -18 section (CH-10).
    if (this.route.snapshot.queryParamMap.get('section') === 'inspections') {
      this.activeTab = 'logbook';
      this.openSection = 'inspections';
    }
    // Deep link from the Flight Records page: open the -12 section (CH-19/CH-20).
    if (this.route.snapshot.queryParamMap.get('section') === 'flight-records') {
      this.activeTab = 'logbook';
      this.openSection = 'flight-records';
    }
    this.loading = true;
    this.unitItemService.getUnitItem(id).subscribe(
      item => {
        this.item = item;
        this.loading = false;
        this.loadWorkOrders(item.code);
      },
      () => { this.error = 'Failed to load asset.'; this.loading = false; }
    );
    this.unitItemService.getLogbook(id).subscribe(entries => this.logbook = entries);
    this.unitItemService.getHistory(id).subscribe(records => this.history = records);
    this.programService.getPrograms(id).subscribe(list => this.programs = list);
    this.programService.getInspections(id).subscribe(list => this.inspections = list);
    this.unitItemService.getEngines(id).subscribe(list => this.engines = list);
    this.flightService.getFlightRecords(id).subscribe(list => this.flightRecords = list);
    this.programService.getReferences().subscribe(list => this.references = list);
    this.programService.getInspectionItems().subscribe(list => this.inspectionItems = list);
    this.programService.getModifications(id).subscribe(list => this.modifications = list);
    this.programService.getDirectives(id).subscribe(list => this.directives = list);
    this.programService.getActivityCards().subscribe(list => this.activityCards = list);
    this.unitItemService.getUnitItems().subscribe(list => this.allAssets = list);
    this.defectService.getMostSerious(id).subscribe(s => this.mostSerious = s);
    this.componentService.getParts(id).subscribe(list => this.parts = list);
    this.componentService.getLifeExtensions(undefined, id).subscribe(list => this.lifeExtensions = list);
    this.defectService.getRecurringDefects().subscribe(list =>
      this.recurringDefects = list.filter(r => r.assetId === id));
    this.componentService.getCarryForwards(id).subscribe(list =>
      this.carryForwards = list.filter(c => (c.status || '').toUpperCase() !== 'CLOSED'));
    this.componentService.getCannibalizations(id).subscribe(list => this.cannibalizations = list);
    // Phase B (CH-06/CH-22): run the due-transfer check when the detail
    // page loads, BEFORE loading the defects list — due items reflect on
    // form -13 the moment it is opened. The page still loads if the
    // check fails; the defects list is then loaded as-is.
    this.flightService.runDueTransfer(id).subscribe(
      result => {
        this.dueTransferResult = result;
        this.loadDefects(id);
        this.reloadInspections();
        this.reloadPrograms();
      },
      () => this.loadDefects(id)
    );
  }

  /** Twin-engine aircraft: two engine rows (CC-02). Drives the engine
   *  picker in the inspection form and the 2nd-engine fields of the
   *  flight form — the frontend does not duplicate the twin-type list. */
  isTwinEngine(): boolean {
    return this.engines.length === 2;
  }

  /** Reload the engines list (their totals change on EndDay). */
  private reloadEngines(): void {
    if (this.item == null) { return; }
    this.unitItemService.getEngines(this.item.id).subscribe(list => this.engines = list);
  }

  /**
   * Due Soon — Complete Early (CH-12, OR planning): inspections due
   * within 2 days, or already DUE / OVERDUE. They are done today,
   * together with other work, so the mission goes without a due inspection.
   */
  get dueSoonInspections(): Inspection[] {
    const today = new Date(); today.setHours(0, 0, 0, 0);
    const inTwoDays = new Date(today.getTime() + 2 * 86400000);
    return this.inspections.filter(i => {
      const s = (i.status || '').toUpperCase();
      if (s === 'DUE' || s === 'OVERDUE') { return true; }
      if (!i.nextDueDate) { return false; }
      const due = new Date(i.nextDueDate); due.setHours(0, 0, 0, 0);
      return due.getTime() >= today.getTime() && due.getTime() <= inTwoDays.getTime();
    });
  }

  /**
   * Complete an inspection now (CH-11): records the actual done hours/date
   * (defaults: the aircraft's current total hours / today) and recomputes
   * the next due — PMI/PMP advance on the scheduled grid, OCM/OTHER move
   * with the actual completion. Used by the row Complete button and by
   * Complete Early in the Due Soon list.
   */
  completeInspection(i: Inspection): void {
    if (!this.language.confirm('Complete "' + i.title + '" now? The next due is recomputed from the completion'
        + ' (PMI/PMP stay on the scheduled grid; OCM moves with the actual completion).')) {
      return;
    }
    this.inspectionMessage = '';
    this.error = '';
    const payload: InspectionCompleteRequest = {};
    this.programService.completeInspection(i.id, payload).subscribe(
      done => {
        this.inspectionMessage = 'Completed "' + done.title + '" at '
          + (done.lastDoneHours != null ? done.lastDoneHours + 'h' : 'current hours')
          + ' on ' + (done.lastDoneDate || 'today')
          + ' — next due ' + (done.nextDueHours != null ? done.nextDueHours + 'h' : '—')
          + (done.nextDueDate ? ' / ' + done.nextDueDate : '') + '.';
        this.reloadInspections();
      },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to complete inspection.'; }
    );
  }

  /** Whether an inspection can be completed (transferred/cancelled items cannot). */
  canCompleteInspection(i: Inspection): boolean {
    const s = (i.status || '').toUpperCase();
    return s !== 'TRANSFERRED' && s !== 'CANCELLED' && s !== 'COMPLETED';
  }

  /** Closed defects of this asset (the "Closed Defects" section) plus the
   *  OPEN Form -13 records (the -13 section). Faults transferred to form
   *  -14 (IN_14) live on the -14 register, not in the closed list. */
  private loadDefects(id: number): void {
    this.defectService.getDefects(id).subscribe(list => {
      this.defectsClosed = list.filter(d => (d.status || '').toUpperCase() === 'CLOSED');
    });
    this.loadForm13s(id);
  }

  /** OPEN Form -13 records of the asset, newest first (empty when none is open). */
  private loadForm13s(id: number): void {
    this.defectService.getForm13ByAsset(id).subscribe(
      list => {
        this.form13s = list || [];
      },
      () => { this.form13s = []; }
    );
  }

  /** Defects on all open Form -13 records (section badge). */
  get form13DefectCount(): number {
    return this.form13s.reduce((n, r) => n + (r.defects || []).length, 0);
  }

  /** One defect's disposition on its Form -13. */
  disposition(d: Defect): string {
    const s = (d.status || '').toUpperCase();
    if (s === 'IN_14') { return 'Transferred to -14'; }
    if (s === 'CARRIED_FORWARD') {
      return d.carriedForwardToForm13Id
        ? 'Carried forward to Form 13 #' + d.carriedForwardToForm13Id : 'Carried Forward';
    }
    if (s === 'CLOSED') {
      return d.workOrderNumber ? 'Corrected via ' + d.workOrderNumber : 'Closed';
    }
    return 'Open — not yet dispositioned';
  }

  /** Whether a Form -13 still has defects with no disposition — it cannot close yet. */
  hasUndispositioned(r: Form13Record): boolean {
    return (r.defects || []).some(d => {
      const s = (d.status || '').toUpperCase();
      return s === 'OPEN' || s === 'IN_PROGRESS' || s === 'DEFERRED';
    });
  }

  /** Titles of the still-undispositioned defects of a Form -13 (close hint). */
  undispositionedTitles(r: Form13Record): string {
    return (r.defects || []).filter(d => {
      const s = (d.status || '').toUpperCase();
      return s === 'OPEN' || s === 'IN_PROGRESS' || s === 'DEFERRED';
    }).map(d => d.title).join(', ');
  }

  /** Open a Form -13 for this aircraft (only when none is open). */
  openForm13(): void {
    if (this.item == null) { return; }
    this.error = '';
    this.defectService.createForm13(this.item.id).subscribe(
      () => { if (this.item != null) { this.loadDefects(this.item.id); } },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to open Form 13.'; }
    );
  }

  /** Close a Form -13 — allowed only when every defect on it is dispositioned. */
  closeForm13(r: Form13Record): void {
    if (this.item == null) { return; }
    if (this.hasUndispositioned(r)) { return; }
    if (!this.language.confirm('Close Form 13 #' + r.id + '? All its defects are dispositioned.')) { return; }
    this.error = '';
    this.dueCheckMessage = '';
    this.defectService.closeForm13(r.id).subscribe(
      () => {
        this.dueCheckMessage = 'Form 13 #' + r.id + ' closed.';
        if (this.item != null) { this.loadDefects(this.item.id); }
      },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to close Form 13.'; }
    );
  }

  // ---- Multi-defect entry on Form -13 ----
  emptyDefectRow(): Partial<DefectRequest> {
    return { title: '', description: '', ataChapter: '', statusSymbol: 'DIAGONAL', reportedBy: '', grounding: false };
  }

  startAddDefects(r: Form13Record): void {
    this.addDefectsForm13 = r;
    this.defectRows = [this.emptyDefectRow()];
    this.defectsError = '';
    this.defectsModalOpen = true;
  }

  addDefectRow(): void {
    this.defectRows.push(this.emptyDefectRow());
  }

  removeDefectRow(index: number): void {
    this.defectRows.splice(index, 1);
  }

  cancelAddDefects(): void {
    this.addDefectsForm13 = null;
    this.defectRows = [];
    this.defectsModalOpen = false;
  }

  /** Save all rows in one call; each row becomes one defect on the Form -13. */
  saveDefects(): void {
    if (this.item == null || this.addDefectsForm13 == null) { return; }
    this.defectsError = '';
    const today = new Date().toISOString().substring(0, 10);
    const requests: DefectRequest[] = [];
    for (const row of this.defectRows) {
      if (!(row.title || '').trim() || !(row.ataChapter || '').trim()) {
        this.defectsError = 'Every defect needs a title and an ATA chapter.';
        return;
      }
      requests.push({
        assetId: this.item.id,
        title: (row.title || '').trim(),
        description: (row.description || '').trim() || '',
        ataChapter: (row.ataChapter || '').trim(),
        statusSymbol: row.statusSymbol || 'DIAGONAL',
        status: 'OPEN',
        reportedBy: (row.reportedBy || '').trim() || '',
        flightHoursAtReport: null,
        flightCyclesAtReport: null,
        reportedDate: today,
        grounding: !!row.grounding
      });
    }
    if (requests.length === 0) {
      this.defectsError = 'Add at least one defect.';
      return;
    }
    const form13Id = this.addDefectsForm13.id;
    this.defectService.addDefects(form13Id, requests).subscribe(
      () => { this.cancelAddDefects(); if (this.item != null) { this.loadDefects(this.item.id); } },
      err => { this.defectsError = (err && err.error && err.error.message) || 'Failed to add defects.'; }
    );
  }

  /** Manual trigger of the due-transfer engine from the Open Defects section. */
  runDueCheck(): void {
    if (this.item == null) { return; }
    this.dueCheckMessage = '';
    this.error = '';
    const id = this.item.id;
    this.flightService.runDueTransfer(id).subscribe(
      result => {
        this.dueTransferResult = result;
        this.dueCheckMessage = result.created === 0 && (result.workOrders || 0) === 0
          ? 'Due check: nothing due — no new defects.'
          : 'Due check: ' + result.created + ' new defect(s) ('
            + result.inspections + ' inspection(s), ' + result.programs + ' program(s))'
            + ((result.workOrders || 0) > 0 ? ' and ' + result.workOrders + ' work order(s) created.' : '.');
        this.loadDefects(id);
        this.reloadInspections();
        this.reloadPrograms();
      },
      err => { this.error = (err && err.error && err.error.message) || 'Due check failed.'; }
    );
  }

  // ---- Form 14-2408 transfer from inside form -13 (Phase E, CH-30) ----
  /** True while the "Transfer to -14" form is open as a modal dialog. */
  transferModalOpen = false;
  /** Save error of the transfer form; shown inside the modal only. */
  transferError = '';
  /** Defect the transfer modal is open for; null while closed. */
  transferDefect: Defect | null = null;
  transferForm: any = { reasonForDelay: '', authorisedBy: '', reEnterByDate: '', transferredBy: '', reasonType: '' };

  /** A defect can be transferred to -14 only as Red - (DASH) or Red / (DIAGONAL) and only when non-grounding. */
  canTransferToFourteen(d: Defect): boolean {
    return (d.status === 'OPEN' || d.status === 'IN_PROGRESS')
      && !d.grounding
      && (d.statusSymbol === 'DASH' || d.statusSymbol === 'DIAGONAL');
  }

  startTransferToFourteen(d: Defect, event: Event): void {
    event.stopPropagation();
    this.transferDefect = d;
    this.transferForm = { reasonForDelay: '', authorisedBy: '', reEnterByDate: '', transferredBy: '', reasonType: '' };
    this.transferError = '';
    this.transferModalOpen = true;
  }

  cancelTransfer(): void {
    this.transferDefect = null;
    this.transferModalOpen = false;
  }

  /** Same defer endpoint as the defect detail page's Fix-or-Defer Gate. */
  saveTransfer(): void {
    if (this.transferDefect == null) { return; }
    if (!this.language.confirm('Transfer "' + this.transferDefect.title + '" to Form -14? It will leave Form -13 (status IN-14).')) { return; }
    this.transferError = '';
    const payload = { ...this.transferForm };
    if (!payload.reasonType) { delete payload.reasonType; }
    const id = this.transferDefect.id;
    this.defectService.deferDefect(id, payload).subscribe(
      () => {
        this.cancelTransfer();
        this.dueCheckMessage = 'Fault transferred to Form -14 (IN-14).';
        if (this.item != null) { this.loadDefects(this.item.id); }
      },
      err => { this.transferError = (err && err.error && err.error.message) || 'Failed to transfer fault.'; }
    );
  }

  // ---- Form 12-2408 flight records (Phase C, CH-13–CH-20) ----

  emptyFlightForm(): {
    flightDate: string; flightHours: number | null; flightMinutes: number | null;
    landings: number | null; autoRotations: number | null; hotStarts: number | null;
    organization: string; station: string;
    engine1Serial: string; engine2Serial: string;
    engine1Hours: number | null; engine2Hours: number | null;
    crew: { role: string; name: string }[];
  } {
    return {
      flightDate: new Date().toISOString().substring(0, 10),
      flightHours: 0, flightMinutes: 0,
      landings: 0, autoRotations: 0, hotStarts: 0,
      organization: '', station: '',
      engine1Serial: '', engine2Serial: '',
      engine1Hours: null, engine2Hours: null,
      crew: [{ role: 'PILOT', name: '' }]
    };
  }

  startCreateFlightRecord(): void {
    this.editingFlightRecord = null;
    this.flightForm = this.emptyFlightForm();
    this.flightError = '';
    this.flightModalOpen = true;
  }

  startEditFlightRecord(f: FlightRecord): void {
    this.editingFlightRecord = f;
    this.flightForm = {
      flightDate: f.flightDate || '', flightHours: f.flightHours, flightMinutes: f.flightMinutes,
      landings: f.landings, autoRotations: f.autoRotations, hotStarts: f.hotStarts,
      organization: f.organization || '', station: f.station || '',
      engine1Serial: f.engine1Serial || '', engine2Serial: f.engine2Serial || '',
      engine1Hours: f.engine1Hours, engine2Hours: f.engine2Hours,
      crew: (f.crew || []).map(c => ({ role: c.role, name: c.name }))
    };
    if (this.flightForm.crew.length === 0) {
      this.flightForm.crew = [{ role: 'PILOT', name: '' }];
    }
    this.flightError = '';
    this.flightModalOpen = true;
  }

  cancelFlightRecord(): void {
    this.editingFlightRecord = null;
    this.flightForm = this.emptyFlightForm();
    this.flightModalOpen = false;
  }

  addCrewRow(): void {
    this.flightForm.crew.push({ role: 'PASSENGER', name: '' });
  }

  removeCrewRow(index: number): void {
    this.flightForm.crew.splice(index, 1);
  }

  /** Flight time as entered: hours + minutes. */
  flightTimeText(f: FlightRecord): string {
    return (f.flightHours || 0) + 'h ' + (f.flightMinutes || 0) + 'm';
  }

  /** Only the last flight record can be edited (CH-16, control 3). */
  isLastFlightRecord(f: FlightRecord): boolean {
    if (!this.flightRecords.length) { return false; }
    return Math.max.apply(null, this.flightRecords.map(r => r.id)) === f.id;
  }

  /** Editable only while it is the last record and still OPEN. */
  canEditFlightRecord(f: FlightRecord): boolean {
    return this.isLastFlightRecord(f) && (f.status || '').toUpperCase() === 'OPEN';
  }

  /** Why the Edit button is disabled, shown as a hint. */
  editFlightRecordHint(f: FlightRecord): string {
    if ((f.status || '').toUpperCase() === 'CLOSED') {
      return 'Closed (EndDay done) — a closed record cannot be edited.';
    }
    if (!this.isLastFlightRecord(f)) {
      return 'Only the last flight record can be edited.';
    }
    return '';
  }

  /** Reload the flight records list after a create, edit or EndDay. */
  private reloadFlightRecords(): void {
    if (this.item == null) { return; }
    this.flightService.getFlightRecords(this.item.id).subscribe(list => this.flightRecords = list);
  }

  /** Reload the asset (totals change on EndDay) and the log book (EndDay writes a FLIGHT entry). */
  private reloadAssetAndLogbook(): void {
    if (this.item == null) { return; }
    const id = this.item.id;
    this.unitItemService.getUnitItem(id).subscribe(item => { this.item = item; });
    this.unitItemService.getLogbook(id).subscribe(entries => this.logbook = entries);
  }

  saveFlightRecord(): void {
    if (this.item == null) { return; }
    this.flightError = '';
    const f = this.flightForm;
    const crew = f.crew
      .filter(c => (c.name || '').trim() !== '')
      .map(c => ({ role: c.role, name: (c.name || '').trim() }));
    if (this.editingFlightRecord == null) {
      const payload: FlightRecordRequest = {
        assetId: this.item.id,
        flightDate: f.flightDate || null,
        flightHours: f.flightHours == null ? 0 : f.flightHours,
        flightMinutes: f.flightMinutes == null ? 0 : f.flightMinutes,
        landings: f.landings, autoRotations: f.autoRotations, hotStarts: f.hotStarts,
        organization: (f.organization || '').trim() || null,
        station: (f.station || '').trim() || null,
        engine1Serial: (f.engine1Serial || '').trim() || null,
        engine2Serial: (f.engine2Serial || '').trim() || null,
        engine1Hours: f.engine1Hours, engine2Hours: f.engine2Hours,
        crew
      };
      this.flightService.createFlightRecord(payload).subscribe(
        () => { this.cancelFlightRecord(); this.reloadFlightRecords(); },
        err => { this.flightError = (err && err.error && err.error.message) || 'Failed to create flight record.'; }
      );
    } else {
      const payload: FlightRecordUpdateRequest = {
        flightDate: f.flightDate || null,
        flightHours: f.flightHours == null ? 0 : f.flightHours,
        flightMinutes: f.flightMinutes == null ? 0 : f.flightMinutes,
        landings: f.landings, autoRotations: f.autoRotations, hotStarts: f.hotStarts,
        organization: (f.organization || '').trim() || null,
        station: (f.station || '').trim() || null,
        engine1Serial: (f.engine1Serial || '').trim() || null,
        engine2Serial: (f.engine2Serial || '').trim() || null,
        engine1Hours: f.engine1Hours, engine2Hours: f.engine2Hours,
        crew
      };
      this.flightService.updateFlightRecord(this.editingFlightRecord.id, payload).subscribe(
        () => { this.cancelFlightRecord(); this.reloadFlightRecords(); },
        err => { this.flightError = (err && err.error && err.error.message) || 'Failed to update flight record.'; }
      );
    }
  }

  /**
   * Save_EndDay (CH-17): transfer the day's hours/landings to form -13,
   * run the due-transfer engine, and close the record. Then reload the
   * records, the asset totals, the log book and the defects list.
   */
  endDayFlightRecord(f: FlightRecord): void {
    if (this.item == null) { return; }
    if (!this.language.confirm('Close the day for ' + f.flightDate + ' (' + this.flightTimeText(f)
        + ')? The flight time is transferred to form -13, the due check runs, and the record closes.')) {
      return;
    }
    this.endDayMessage = '';
    this.error = '';
    const id = this.item.id;
    this.flightService.endDayFlightRecord(f.id).subscribe(
      (result: EndDayResult) => {
        this.endDayMessage = 'EndDay done: ' + result.flightRecord.flightDate
          + ' closed. Aircraft totals now ' + result.totalHours + 'h, '
          + result.totalLandings + ' landings, ' + result.totalCycles + ' cycles.'
          + (result.transfer.created > 0
            ? ' Due check created ' + result.transfer.created + ' new defect(s).' : ' No due items.')
          + ((result.transfer.workOrders || 0) > 0
            ? ' ' + result.transfer.workOrders + ' work order(s) created from due programs.' : '');
        this.reloadFlightRecords();
        this.reloadAssetAndLogbook();
        this.reloadEngines();
        this.loadDefects(id);
        this.reloadInspections();
        this.reloadPrograms();
      },
      err => { this.error = (err && err.error && err.error.message) || 'EndDay failed.'; }
    );
  }

  /** Work orders of this asset, split open/closed; test records follow their WOs. */
  private loadWorkOrders(assetCode: string): void {
    this.workOrderService.getWorkOrders().subscribe(list => {
      const mine = list.filter(w => w.assetCode === assetCode);
      this.workOrdersOpen = mine.filter(w =>
        ['COMPLETED', 'VERIFIED', 'CANCELLED'].indexOf((w.status || '').toUpperCase()) === -1);
      this.workOrdersClosed = mine.filter(w =>
        ['COMPLETED', 'VERIFIED', 'CANCELLED'].indexOf((w.status || '').toUpperCase()) !== -1);
      const numbers = mine.map(w => w.woNumber);
      this.workOrderService.getTestRecords().subscribe(all =>
        this.testRecords = all.filter(t => numbers.indexOf(t.woNumber) !== -1));
    });
  }

  /** Title of the activity card a program (-16) comes from. */
  cardTitle(activityCardId: number): string {
    const card = this.activityCards.find(c => c.id === activityCardId);
    return card ? card.taskNumber + ' — ' + card.title : '';
  }

  /** Photo for the asset type (Iranian fleet, per-type photo). */
  imageFor(item: { type: string }): string {
    return photoForType(item.type);
  }

  /** Remaining life as a fraction of the limit (hours), or null when unknown. */
  remainingHoursFraction(p: PartItem): number | null {
    if (p.lifeLimitHours == null || p.tsnHours == null || p.lifeLimitHours <= 0) { return null; }
    return (p.lifeLimitHours - p.tsnHours) / p.lifeLimitHours;
  }

  /** Remaining life as a fraction of the limit (cycles), or null when unknown. */
  remainingCyclesFraction(p: PartItem): number | null {
    if (p.lifeLimitCycles == null || p.csnCycles == null || p.lifeLimitCycles <= 0) { return null; }
    return (p.lifeLimitCycles - p.csnCycles) / p.lifeLimitCycles;
  }

  /** Days until the calendar life limit, or null when there is none. */
  remainingDays(p: PartItem): number | null {
    if (!p.lifeLimitDate) { return null; }
    const today = new Date(); today.setHours(0, 0, 0, 0);
    const due = new Date(p.lifeLimitDate); due.setHours(0, 0, 0, 0);
    return Math.round((due.getTime() - today.getTime()) / 86400000);
  }

  /**
   * Near-life-limit warning: ≤10% of life remains (hours or cycles), or the
   * calendar limit falls within 30 days. The 10% threshold is the rule;
   * the 30-day window covers calendar limits, which have no percentage.
   */
  lifeWarning(p: PartItem): boolean {
    if (!p.lifeLimited) { return false; }
    const h = this.remainingHoursFraction(p);
    if (h != null && h <= 0.10) { return true; }
    const c = this.remainingCyclesFraction(p);
    if (c != null && c <= 0.10) { return true; }
    const d = this.remainingDays(p);
    if (d != null && d <= 30) { return true; }
    return false;
  }

  lifeRemainingText(p: PartItem): string {
    const bits: string[] = [];
    const h = this.remainingHoursFraction(p);
    if (h != null) { bits.push(Math.round(h * 100) + '% hours'); }
    const c = this.remainingCyclesFraction(p);
    if (c != null) { bits.push(Math.round(c * 100) + '% cycles'); }
    const d = this.remainingDays(p);
    if (d != null) { bits.push(d + ' days'); }
    return bits.length ? bits.join(' · ') : '—';
  }

  /** Programs due soon or overdue (CAMP Due List language). */
  programsDueCount(): number {
    return this.programs.filter(p => {
      const s = (p.status || '').toUpperCase().replace(/[_\s]/g, '');
      return s === 'OVERDUE' || s === 'DUESOON' || s === 'DUE';
    }).length;
  }

  /** Special inspections (-18) due or overdue. */
  inspectionsDueCount(): number {
    return this.inspections.filter(i => {
      const s = (i.status || '').toUpperCase().replace(/[_\s]/g, '');
      return s === 'OVERDUE' || s === 'DUE';
    }).length;
  }

  /** Directives still pending review / compliance. */
  directivesPendingCount(): number {
    return this.directives.filter(d => {
      const s = (d.status || '').toUpperCase().replace(/[_\s]/g, '');
      return s === 'PENDING' || s === 'OVERDUE' || s === 'APPLICABLE';
    }).length;
  }

  /** Life-limited parts within 10% of life or 30 days of the calendar limit. */
  partsNearLimitCount(): number {
    return this.parts.filter(p => this.lifeWarning(p)).length;
  }

  inspectionStatusClass(status: string): string {
    switch ((status || '').toUpperCase().replace(/[_\s]/g, '')) {
      case 'OVERDUE': return 'pill-overdue';
      case 'DUE': return 'pill-update';
      case 'COMPLETED': return 'pill-ok';
      default: return 'pill-neutral';
    }
  }

  directiveStatusClass(status: string): string {
    switch ((status || '').toUpperCase().replace(/[_\s]/g, '')) {
      case 'OVERDUE': return 'pill-overdue';
      case 'PENDING': case 'APPLICABLE': return 'pill-update';
      case 'COMPLIED': return 'pill-ok';
      default: return 'pill-neutral';
    }
  }

  /** Assemblies of this asset as a flat dropdown list (indented by tree depth). */
  get flatAssemblies(): { id: number; label: string }[] {
    const out: { id: number; label: string }[] = [];
    const walk = (list: Assembly[], depth: number): void => {
      for (const a of list || []) {
        out.push({ id: a.id, label: '— '.repeat(depth) + a.name + ' (' + a.code + ')' });
        walk(a.children || [], depth + 1);
      }
    };
    walk(this.item ? this.item.assemblies : [], 0);
    return out;
  }

  emptyPartForm(): Partial<PartRequest> {
    return {
      assemblyId: null, partNumber: '', serialNumber: '', nomenclature: '', manufacturer: '',
      status: 'INSTALLED', tsnHours: 0, csnCycles: 0, tsoHours: 0,
      lifeLimitHours: null, lifeLimitCycles: null, lifeLimitDate: '',
      releaseCertNumber: '', installedDate: ''
    };
  }

  startCreatePart(): void {
    this.editingPartId = null;
    this.partForm = this.emptyPartForm();
    this.selectedCatalogId = null;
    this.loadPartCatalog();
    this.partError = '';
    this.partModalOpen = true;
  }

  startEditPart(p: PartItem): void {
    this.editingPartId = p.id;
    this.selectedCatalogId = null;
    this.loadPartCatalog();
    this.partForm = {
      assemblyId: p.assemblyId != null ? p.assemblyId : null,
      partNumber: p.partNumber, serialNumber: p.serialNumber,
      nomenclature: p.nomenclature, manufacturer: p.manufacturer || '',
      status: p.status, tsnHours: p.tsnHours, csnCycles: p.csnCycles,
      tsoHours: p.tsoHours != null ? p.tsoHours : 0,
      lifeLimitHours: p.lifeLimitHours, lifeLimitCycles: p.lifeLimitCycles,
      lifeLimitDate: p.lifeLimitDate || '',
      releaseCertNumber: p.releaseCertNumber || '',
      installedDate: p.installedDate || ''
    };
    this.partError = '';
    this.partModalOpen = true;
  }

  deletePart(p: PartItem): void {
    if (!this.language.confirm('Delete part "' + p.nomenclature + '" (' + p.serialNumber + ')?')) { return; }
    this.componentService.deletePart(p.id).subscribe(
      () => this.reloadParts(),
      err => { this.partError = (err && err.error && err.error.message) || 'Failed to delete part.'; }
    );
  }

  /** Load the parts bank of this helicopter's type. */
  loadPartCatalog(): void {
    if (this.item == null) { this.partCatalog = []; return; }
    this.componentService.getPartCatalog(undefined, this.item.type).subscribe(
      list => this.partCatalog = list,
      () => this.partCatalog = []
    );
  }

  /** Picking a bank part fills number/name/manufacturer/life limits;
   *  the unique serial is still entered by hand. */
  onCatalogPick(): void {
    const entry = this.partCatalog.find(i => i.id === this.selectedCatalogId);
    if (!entry) { return; }
    this.partForm.partNumber = entry.partNumber;
    this.partForm.nomenclature = entry.nomenclature;
    this.partForm.manufacturer = entry.manufacturer || '';
    this.partForm.lifeLimitHours = entry.lifeLimitHours;
    this.partForm.lifeLimitCycles = entry.lifeLimitCycles;
  }

  cancelPart(): void {
    this.editingPartId = null;
    this.partForm = this.emptyPartForm();
    this.partModalOpen = false;
  }

  emptyAssemblyForm(): Partial<AssemblyRequest> {
    return { assetId: null, parentAssemblyId: null, name: '', assemblyType: 'SUB_ASSEMBLY', position: '', code: '' };
  }

  startCreateAssembly(parent: Assembly | null): void {
    this.editingAssemblyId = null;
    this.assemblyForm = this.emptyAssemblyForm();
    if (this.item != null) { this.assemblyForm.assetId = this.item.id; }
    this.assemblyForm.parentAssemblyId = parent != null ? parent.id : null;
    this.assemblyForm.assemblyType = parent != null ? 'SUB_ASSEMBLY' : 'MAJOR_ASSEMBLY';
    this.assemblyError = '';
    this.assemblyModalOpen = true;
  }

  startEditAssembly(a: Assembly): void {
    this.editingAssemblyId = a.id;
    this.assemblyForm = {
      assetId: this.item != null ? this.item.id : null,
      parentAssemblyId: this.parentAssemblyIdOf(a.id),
      name: a.name, assemblyType: a.assemblyType, position: a.position || '', code: a.code
    };
    this.assemblyError = '';
    this.assemblyModalOpen = true;
  }

  cancelAssembly(): void {
    this.editingAssemblyId = null;
    this.assemblyForm = this.emptyAssemblyForm();
    this.assemblyModalOpen = false;
  }

  saveAssembly(): void {
    this.assemblyError = '';
    const payload = { ...this.assemblyForm, position: this.assemblyForm.position || null };
    const request = this.editingAssemblyId != null
      ? this.componentService.updateAssembly(this.editingAssemblyId, payload)
      : this.componentService.createAssembly(payload);
    request.subscribe(
      () => { this.cancelAssembly(); this.reloadItem(); },
      err => { this.assemblyError = (err && err.error && err.error.message) || 'Failed to save assembly.'; }
    );
  }

  deleteAssembly(a: Assembly): void {
    if (!this.language.confirm('Delete assembly "' + a.name + '" (' + a.code + ')?')) { return; }
    this.componentService.deleteAssembly(a.id).subscribe(
      () => this.reloadItem(),
      err => { this.assemblyError = (err && err.error && err.error.message) || 'Failed to delete assembly.'; }
    );
  }

  /** Parent assembly id of a tree node, or null for a top-level assembly. */
  private parentAssemblyIdOf(id: number): number | null {
    let found: number | null = null;
    const walk = (list: Assembly[], parentId: number | null): void => {
      for (const a of list || []) {
        if (a.id === id) { found = parentId; }
        walk(a.children || [], a.id);
      }
    };
    walk(this.item ? this.item.assemblies : [], null);
    return found;
  }

  /** Parent choices for the assembly form: every assembly except the
   *  one being edited and its descendants (no cycles). */
  get assemblyParentOptions(): { id: number; label: string }[] {
    const excluded = new Set<number>();
    if (this.editingAssemblyId != null) {
      const collect = (list: Assembly[]): void => {
        for (const a of list || []) {
          if (a.id === this.editingAssemblyId || excluded.has(this.parentAssemblyIdOf(a.id) as number)) {
            excluded.add(a.id);
          }
          collect(a.children || []);
        }
      };
      collect(this.item ? this.item.assemblies : []);
    }
    return this.flatAssemblies.filter(o => !excluded.has(o.id));
  }

  /** Reload the asset detail (assembly tree) after an assembly change. */
  private reloadItem(): void {
    if (this.item == null) { return; }
    this.unitItemService.getUnitItem(this.item.id).subscribe(item => this.item = item);
  }

  /** Activity cards that do not yet have a program for this aircraft. */
  get availableCards(): ActivityCard[] {
    const used = new Set(this.programs.map(p => p.activityCardId));
    return this.activityCards.filter(c => !used.has(c.id));
  }

  emptyProgramForm(): Partial<ProgramRequest> {
    return {
      assetId: null, activityCardId: null, title: '',
      intervalHours: null, intervalCycles: null, intervalDays: null,
      lastDoneHours: null, lastDoneDate: '',
      nextDueHours: null, nextDueDate: ''
    };
  }

  startCreateProgram(): void {
    this.programForm = this.emptyProgramForm();
    if (this.item != null) { this.programForm.assetId = this.item.id; }
    this.programError = '';
    this.programModalOpen = true;
  }

  cancelProgram(): void {
    this.programForm = this.emptyProgramForm();
    this.programModalOpen = false;
  }

  /** Reload the programs list after a program is created or (de)activated. */
  private reloadPrograms(): void {
    if (this.item == null) { return; }
    this.programService.getPrograms(this.item.id).subscribe(list => this.programs = list);
  }

  saveProgram(): void {
    this.programError = '';
    const payload = {
      ...this.programForm,
      title: (this.programForm.title || '').trim() || null,
      lastDoneDate: this.programForm.lastDoneDate || null,
      nextDueDate: this.programForm.nextDueDate || null
    };
    this.programService.createProgram(payload).subscribe(
      () => { this.cancelProgram(); this.reloadPrograms(); },
      err => { this.programError = (err && err.error && err.error.message) || 'Failed to create program.'; }
    );
  }

  /** A program is suspended when its status is SUSPENDED. */
  isProgramSuspended(p: MaintenanceProgram): boolean {
    return (p.status || '').toUpperCase() === 'SUSPENDED';
  }

  /** A program is finished when its status is COMPLETED. */
  isProgramCompleted(p: MaintenanceProgram): boolean {
    return (p.status || '').toUpperCase() === 'COMPLETED';
  }

  /** Suspend an active program, or reactivate a suspended one. */
  toggleProgramStatus(p: MaintenanceProgram): void {
    const target = this.isProgramSuspended(p) ? 'ACTIVE' : 'SUSPENDED';
    this.error = '';
    this.programService.updateProgramStatus(p.id, target).subscribe(
      () => this.reloadPrograms(),
      err => { this.error = (err && err.error && err.error.message) || 'Failed to update program status.'; }
    );
  }

  /** The open work order generated from this program, if one exists. */
  programWorkOrder(p: MaintenanceProgram): WorkOrder | null {
    return this.workOrdersOpen.find(w => w.programId === p.id) || null;
  }

  /**
   * A program's due has arrived: due date today or past, or due hours
   * reached against the aircraft's total hours — the same rule as the
   * backend due-transfer engine (and the manual generate endpoint).
   */
  isProgramDue(p: MaintenanceProgram): boolean {
    const s = (p.status || '').toUpperCase();
    if (s === 'DUE' || s === 'OVERDUE') { return true; }
    if (p.nextDueDate) {
      const today = new Date(); today.setHours(0, 0, 0, 0);
      const due = new Date(p.nextDueDate); due.setHours(0, 0, 0, 0);
      if (due.getTime() <= today.getTime()) { return true; }
    }
    if (p.nextDueHours != null && this.item != null && this.item.totalHours != null) {
      return p.nextDueHours <= this.item.totalHours;
    }
    return false;
  }

  /**
   * Whether the Generate Work Order button may run for this program:
   * only live, due programs without an open work order. A TRANSFERRED
   * program may generate again once its earlier order is terminal
   * (COMPLETED / VERIFIED / CANCELLED) — the backend enforces the same
   * rules and is the authority against duplicates.
   */
  canGenerateWorkOrder(p: MaintenanceProgram): boolean {
    const s = (p.status || '').toUpperCase();
    if (s === 'COMPLETED' || s === 'SUSPENDED') { return false; }
    return this.isProgramDue(p) && this.programWorkOrder(p) == null;
  }

  /** Why the Generate Work Order button is disabled, shown as a hint. */
  generateWorkOrderHint(p: MaintenanceProgram): string {
    const s = (p.status || '').toUpperCase();
    if (s === 'COMPLETED') { return 'Program is completed.'; }
    if (s === 'SUSPENDED') { return 'Program is suspended — activate it first.'; }
    const wo = this.programWorkOrder(p);
    if (wo != null) {
      return 'An open work order already exists for this program (' + wo.woNumber + ').';
    }
    if (!this.isProgramDue(p)) { return 'Program is not due yet.'; }
    return 'Generate a DRAFT work order for this due program.';
  }

  /**
   * Generate a DRAFT work order from a due program (automatic
   * work-order generation, Wave 3). One per program: the backend
   * returns the existing open order instead of creating a duplicate,
   * so pressing again is a no-op — the button then disables itself.
   */
  generateWorkOrderForProgram(p: MaintenanceProgram): void {
    if (!this.canGenerateWorkOrder(p)) { return; }
    this.programMessage = '';
    this.error = '';
    this.workOrderService.generateForProgram(p.id).subscribe(
      wo => {
        this.programMessage = 'Work order ' + wo.woNumber + ' (DRAFT) is linked to program "' + p.title + '".';
        if (this.item != null) { this.loadWorkOrders(this.item.code); }
      },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to generate work order.'; }
    );
  }

  emptyInspectionForm(): {
    itemInspectionId: number | null; title: string; description: string;
    referenceCode: string | null;
    intervalHours: number | null; intervalDays: number | null;
    frequencyWeek: number | null; frequencyMonth: number | null; frequencyYear: number | null;
    lastDoneDate: string; nextDueDate: string;
    nextDueHours: number | null; nextDueLanding: number | null;
    engineSerial: string; dueChangeAuthorization: string; dueChangedBy: string;
    visitType: string; pmpIntervalHours: number | null;
  } {
    return {
      itemInspectionId: null, title: '', description: '', referenceCode: null,
      intervalHours: null, intervalDays: null,
      frequencyWeek: null, frequencyMonth: null, frequencyYear: null,
      lastDoneDate: '', nextDueDate: '',
      nextDueHours: null, nextDueLanding: null,
      engineSerial: '', dueChangeAuthorization: '', dueChangedBy: '',
      visitType: 'OTHER', pmpIntervalHours: null
    };
  }

  startCreateInspection(): void {
    this.editingInspection = null;
    this.inspectionForm = this.emptyInspectionForm();
    this.inspectionError = '';
    this.inspectionModalOpen = true;
  }

  startEditInspection(i: Inspection): void {
    this.editingInspection = i;
    this.inspectionForm = {
      itemInspectionId: i.itemInspectionId, title: i.title, description: i.description || '',
      referenceCode: i.referenceCode || null,
      intervalHours: i.intervalHours, intervalDays: i.intervalDays,
      frequencyWeek: i.frequencyWeek, frequencyMonth: i.frequencyMonth, frequencyYear: i.frequencyYear,
      lastDoneDate: i.lastDoneDate || '', nextDueDate: i.nextDueDate || '',
      nextDueHours: i.nextDueHours, nextDueLanding: i.nextDueLanding,
      engineSerial: i.engineSerial || '', dueChangeAuthorization: '', dueChangedBy: '',
      visitType: i.visitType || 'OTHER', pmpIntervalHours: i.pmpIntervalHours
    };
    this.inspectionError = '';
    this.inspectionModalOpen = true;
  }

  cancelInspection(): void {
    this.editingInspection = null;
    this.inspectionForm = this.emptyInspectionForm();
    this.inspectionModalOpen = false;
  }

  /**
   * Picking an inspection item prefills the title, description, frequency
   * and reference from the item (CH-08); the user can still change them.
   */
  onInspectionItemChange(): void {
    if (this.editingInspection != null) { return; }
    const item = this.inspectionItems.find(x => x.id === this.inspectionForm.itemInspectionId);
    if (!item) { return; }
    this.inspectionForm.title = item.description;
    this.inspectionForm.description = item.description;
    this.inspectionForm.referenceCode = item.referenceCode || null;
    this.inspectionForm.intervalHours = item.frequencyHours;
    this.inspectionForm.intervalDays = item.frequencyDays;
    this.inspectionForm.frequencyWeek = item.frequencyWeek;
    this.inspectionForm.frequencyMonth = item.frequencyMonth;
    this.inspectionForm.frequencyYear = item.frequencyYear;
  }

  /** Reload the inspections list after a create, edit or delete. */
  private reloadInspections(): void {
    if (this.item == null) { return; }
    this.programService.getInspections(this.item.id).subscribe(list => this.inspections = list);
  }

  saveInspection(): void {
    if (this.item == null) { return; }
    this.inspectionError = '';
    const f = this.inspectionForm;
    // CC-02: a twin-engine aircraft needs an engine picked, not free text.
    if (this.isTwinEngine() && !(f.engineSerial || '').trim()) {
      this.inspectionError = 'An engine serial is required for a twin-engine aircraft — pick Engine 1 or Engine 2.';
      return;
    }
    if (this.editingInspection == null) {
      const payload = {
        assetId: this.item.id,
        title: (f.title || '').trim() || null,
        description: (f.description || '').trim() || null,
        referenceCode: f.referenceCode || null,
        itemInspectionId: f.itemInspectionId,
        intervalHours: f.intervalHours, intervalDays: f.intervalDays,
        frequencyWeek: f.frequencyWeek, frequencyMonth: f.frequencyMonth, frequencyYear: f.frequencyYear,
        lastDoneDate: f.lastDoneDate || null, nextDueDate: f.nextDueDate || null,
        nextDueHours: f.nextDueHours, nextDueLanding: f.nextDueLanding,
        engineSerial: (f.engineSerial || '').trim() || null,
        visitType: f.visitType || 'OTHER', pmpIntervalHours: f.pmpIntervalHours
      };
      this.programService.createInspection(payload).subscribe(
        () => { this.cancelInspection(); this.reloadInspections(); },
        err => { this.inspectionError = (err && err.error && err.error.message) || 'Failed to create inspection.'; }
      );
    } else {
      // Edit: only reference, frequency, visit type and last-time /
      // next-due fields are editable — asset, item, title, description
      // and status never change.
      const payload: InspectionUpdateRequest = {
        referenceCode: f.referenceCode || null,
        intervalHours: f.intervalHours, intervalDays: f.intervalDays,
        frequencyWeek: f.frequencyWeek, frequencyMonth: f.frequencyMonth, frequencyYear: f.frequencyYear,
        lastDoneDate: f.lastDoneDate || null, nextDueDate: f.nextDueDate || null,
        nextDueHours: f.nextDueHours, nextDueLanding: f.nextDueLanding,
        engineSerial: (f.engineSerial || '').trim() || null,
        dueChangeAuthorization: (f.dueChangeAuthorization || '').trim() || null,
        dueChangedBy: (f.dueChangedBy || '').trim() || null,
        visitType: f.visitType || 'OTHER', pmpIntervalHours: f.pmpIntervalHours
      };
      this.programService.updateInspection(this.editingInspection.id, payload).subscribe(
        () => { this.cancelInspection(); this.reloadInspections(); },
        err => { this.inspectionError = (err && err.error && err.error.message) || 'Failed to update inspection.'; }
      );
    }
  }

  deleteInspection(i: Inspection): void {
    if (!this.language.confirm('Delete inspection "' + i.title + '"?')) { return; }
    this.error = '';
    this.programService.deleteInspection(i.id).subscribe(
      () => this.reloadInspections(),
      err => { this.error = (err && err.error && err.error.message) || 'Failed to delete inspection.'; }
    );
  }

  /** Frequency as a short text: hours/days/weeks/months/years, whichever is set. */
  inspectionFrequencyText(i: Inspection): string {
    const bits: string[] = [];
    if (i.intervalHours != null) { bits.push(i.intervalHours + 'h'); }
    if (i.intervalDays != null) { bits.push(i.intervalDays + 'd'); }
    if (i.frequencyWeek != null) { bits.push(i.frequencyWeek + 'w'); }
    if (i.frequencyMonth != null) { bits.push(i.frequencyMonth + 'mo'); }
    if (i.frequencyYear != null) { bits.push(i.frequencyYear + 'y'); }
    return bits.length ? bits.join(' / ') : '—';
  }

  /** Reference whose stored file is open in the viewer modal. */
  viewingReference: Reference | null = null;

  /**
   * Open a reference from the inspections grid in the in-app viewer when
   * it has a stored file; open its source link instead when it has none.
   */
  openReferenceFile(referenceId: number): void {
    this.programService.getReference(referenceId).subscribe(
      ref => {
        if (ref.hasFile) {
          this.viewingReference = ref;
        } else if (ref.sourceUrl) {
          window.open(ref.sourceUrl, '_blank', 'noopener');
        }
      },
      () => { /* backend unreachable: leave the row as-is */ }
    );
  }

  /** Whether the inspection's due has passed (due-time changes need authorization). */
  inspectionDuePassed(i: Inspection): boolean {
    const s = (i.status || '').toUpperCase();
    if (s === 'DUE' || s === 'OVERDUE') { return true; }
    if (!i.nextDueDate) { return false; }
    const today = new Date(); today.setHours(0, 0, 0, 0);
    const due = new Date(i.nextDueDate); due.setHours(0, 0, 0, 0);
    return due.getTime() < today.getTime();
  }

  /** Reload the parts list (and their life extensions) after a part is registered. */
  private reloadParts(): void {
    if (this.item == null) { return; }
    const id = this.item.id;
    this.componentService.getParts(id).subscribe(list => this.parts = list);
    this.componentService.getLifeExtensions(undefined, id).subscribe(list => this.lifeExtensions = list);
  }

  savePart(): void {
    this.partError = '';
    const payload = {
      ...this.partForm,
      manufacturer: this.partForm.manufacturer || null,
      lifeLimitDate: this.partForm.lifeLimitDate || null,
      releaseCertNumber: this.partForm.releaseCertNumber || null,
      installedDate: this.partForm.installedDate || null
    };
    const request = this.editingPartId != null
      ? this.componentService.updatePart(this.editingPartId, payload)
      : this.componentService.createPart(payload);
    request.subscribe(
      () => { this.cancelPart(); this.reloadParts(); },
      err => { this.partError = (err && err.error && err.error.message) || 'Failed to save part.'; }
    );
  }

  emptyCannibalizationForm(): Partial<CannibalizationRequest> {
    return {
      donorAssetId: null, receivingAssetId: this.item != null ? this.item.id : null, partId: null,
      cannibalizationNumber: '', reason: '', authorizationBy: '', authorizedDate: '',
      status: 'REQUESTED', removedDate: '', installedDate: ''
    };
  }

  startCreateCannibalization(): void {
    this.cannibalizationForm = this.emptyCannibalizationForm();
    this.donorParts = [];
    this.cannibalizationError = '';
    this.cannibalizationModalOpen = true;
  }

  cancelCannibalization(): void {
    this.cannibalizationForm = this.emptyCannibalizationForm();
    this.donorParts = [];
    this.cannibalizationModalOpen = false;
  }

  /** Donor candidates: every aircraft except the receiving one. */
  get donorCandidates(): UnitItem[] {
    const receiving = this.cannibalizationForm.receivingAssetId;
    return this.allAssets.filter(a => a.id !== receiving);
  }

  /** Load the donor aircraft's parts when the donor changes; clears the chosen part. */
  onDonorChange(): void {
    this.cannibalizationForm.partId = null;
    const donorId = this.cannibalizationForm.donorAssetId;
    if (donorId == null) { this.donorParts = []; return; }
    this.componentService.getParts(donorId).subscribe(list => this.donorParts = list);
  }

  /** Reload the cannibalizations list after one is recorded. */
  private reloadCannibalizations(): void {
    if (this.item == null) { return; }
    this.componentService.getCannibalizations(this.item.id).subscribe(list => this.cannibalizations = list);
  }

  /** Valid next statuses for a cannibalization row; only these get buttons. */
  nextCannibalizationStatuses(c: Cannibalization): string[] {
    return this.cannibalizationNextStatuses[(c.status || '').toUpperCase()] || [];
  }

  /** Button label for a status transition. */
  cannibalizationActionLabel(status: string): string {
    switch (status) {
      case 'AUTHORIZED': return 'Authorize';
      case 'REMOVED': return 'Remove';
      case 'INSTALLED': return 'Install';
      case 'COMPLETED': return 'Complete';
      case 'CANCELLED': return 'Cancel';
      default: return status;
    }
  }

  /** Move a cannibalization to its next status, then refresh the section and the parts lists (a move changes them). */
  changeCannibalizationStatus(c: Cannibalization, status: string): void {
    this.cannibalizationActionError = '';
    this.componentService.updateCannibalizationStatus(c.id, status).subscribe(
      () => { this.reloadCannibalizations(); this.reloadParts(); this.reloadHistory(); },
      err => { this.cannibalizationActionError = (err && err.error && err.error.message) || 'Failed to change cannibalization status.'; }
    );
  }

  /** Reload the historical records (a removal/install writes history entries on both aircraft). */
  private reloadHistory(): void {
    if (this.item == null) { return; }
    this.unitItemService.getHistory(this.item.id).subscribe(records => this.history = records);
  }

  saveCannibalization(): void {
    this.cannibalizationError = '';
    const payload = {
      ...this.cannibalizationForm,
      cannibalizationNumber: (this.cannibalizationForm.cannibalizationNumber || '').trim() || null,
      reason: (this.cannibalizationForm.reason || '').trim() || null,
      authorizationBy: (this.cannibalizationForm.authorizationBy || '').trim() || null,
      authorizedDate: this.cannibalizationForm.authorizedDate || null,
      removedDate: this.cannibalizationForm.removedDate || null,
      installedDate: this.cannibalizationForm.installedDate || null
    };
    this.componentService.createCannibalization(payload).subscribe(
      () => { this.cancelCannibalization(); this.reloadCannibalizations(); },
      err => { this.cannibalizationError = (err && err.error && err.error.message) || 'Failed to record cannibalization.'; }
    );
  }

  setTab(tab: 'logbook' | 'history'): void {
    this.activeTab = tab;
    this.openSection = tab === 'logbook' ? 'logbook-entries' : 'history-records';
  }

  /** Open one accordion section; clicking the open one closes it. */
  toggleSection(name: string): void {
    this.openSection = this.openSection === name ? '' : name;
  }

  openDefect(id: number): void {
    this.router.navigate(['/defects', id]);
  }

  openWorkOrder(id: number): void {
    this.router.navigate(['/work-orders', id]);
  }

  statusClass(status: string): string {
    switch ((status || '').toUpperCase()) {
      case 'SERVICEABLE': case 'ACTIVE': case 'AIRWORTHY': return 'badge-success';
      case 'AOG': case 'UNSERVICEABLE': case 'GROUNDED': return 'badge-danger';
      case 'MAINTENANCE': case 'IN_MAINTENANCE': return 'badge-warning';
      default: return '';
    }
  }

  /** Defect status pills — same mapping as the Defects list page, so the
    Form 13 defects table and the Recurring Defects table read the same
    way as the global list instead of plain text. */
  defectStatusClass(status: string): string {
    switch ((status || '').toUpperCase()) {
      case 'OPEN': return 'badge-danger';
      case 'IN_PROGRESS': return 'badge-warning';
      case 'CLOSED': case 'RESOLVED': return 'badge-success';
      case 'CARRIED_FORWARD': return 'badge-info';
      case 'IN_14': return 'badge-warning';
      default: return '';
    }
  }

  programStatusClass(status: string): string {
    switch ((status || '').toUpperCase().replace(/[_\s]/g, '')) {
      case 'OVERDUE': return 'pill-overdue';
      case 'DUE': case 'DUESOON': return 'pill-update';
      case 'COMPLETED': case 'ACTIVE': return 'pill-ok';
      case 'SUSPENDED': return 'pill-neutral';
      default: return 'pill-neutral';
    }
  }
}
