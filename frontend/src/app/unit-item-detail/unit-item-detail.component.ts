import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';

import { ActivityCard, AdSbRecord, ApiService, Assembly, Cannibalization, CannibalizationRequest, CarryForward, Defect, HistoryRecord, Inspection, LifeExtension, LogbookEntry, MaintenanceProgram, Modification, MostSerious, PartItem, PartRequest, ProgramRequest, RecurringDefect, TestRecord, UnitItem, UnitItemDetail, WorkOrder } from '../api.service';
import { photoForType } from '../type-photos';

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
  modifications: Modification[] = [];
  directives: AdSbRecord[] = [];
  activityCards: ActivityCard[] = [];
  mostSerious: MostSerious | null = null;
  parts: PartItem[] = [];
  lifeExtensions: LifeExtension[] = [];
  defectsOpen: Defect[] = [];
  defectsClosed: Defect[] = [];
  workOrdersOpen: WorkOrder[] = [];
  workOrdersClosed: WorkOrder[] = [];
  recurringDefects: RecurringDefect[] = [];
  carryForwards: CarryForward[] = [];
  cannibalizations: Cannibalization[] = [];
  testRecords: TestRecord[] = [];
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
  /** All aircraft, for the donor/receiving dropdowns of the new-cannibalization form. */
  allAssets: UnitItem[] = [];
  /** Parts of the chosen donor aircraft, for the part dropdown. */
  donorParts: PartItem[] = [];
  /** True while the new-cannibalization form is open as a modal dialog. */
  cannibalizationModalOpen = false;
  /** Save error of the new-cannibalization form; shown inside the modal only. */
  cannibalizationError = '';
  cannibalizationForm: Partial<CannibalizationRequest> = this.emptyCannibalizationForm();
  cannibalizationStatuses = ['REQUESTED', 'AUTHORIZED', 'REMOVED', 'INSTALLED', 'COMPLETED', 'CANCELLED'];
  activeTab: 'logbook' | 'history' = 'logbook';
  /** Which accordion section is open inside the active tab. */
  openSection = 'logbook-entries';

  constructor(private route: ActivatedRoute, private router: Router, private api: ApiService) { }

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.loading = true;
    this.api.getUnitItem(id).subscribe(
      item => {
        this.item = item;
        this.loading = false;
        this.loadWorkOrders(item.code);
      },
      () => { this.error = 'Failed to load asset.'; this.loading = false; }
    );
    this.api.getLogbook(id).subscribe(entries => this.logbook = entries);
    this.api.getHistory(id).subscribe(records => this.history = records);
    this.api.getPrograms(id).subscribe(list => this.programs = list);
    this.api.getInspections(id).subscribe(list => this.inspections = list);
    this.api.getModifications(id).subscribe(list => this.modifications = list);
    this.api.getDirectives(id).subscribe(list => this.directives = list);
    this.api.getActivityCards().subscribe(list => this.activityCards = list);
    this.api.getUnitItems().subscribe(list => this.allAssets = list);
    this.api.getMostSerious(id).subscribe(s => this.mostSerious = s);
    this.api.getParts(id).subscribe(list => this.parts = list);
    this.api.getLifeExtensions(undefined, id).subscribe(list => this.lifeExtensions = list);
    this.api.getRecurringDefects().subscribe(list =>
      this.recurringDefects = list.filter(r => r.assetId === id));
    this.api.getCarryForwards(id).subscribe(list =>
      this.carryForwards = list.filter(c => (c.status || '').toUpperCase() !== 'CLOSED'));
    this.api.getCannibalizations(id).subscribe(list => this.cannibalizations = list);
    this.api.getDefects(id).subscribe(list => {
      this.defectsOpen = list.filter(d => (d.status || '').toUpperCase() !== 'CLOSED');
      this.defectsClosed = list.filter(d => (d.status || '').toUpperCase() === 'CLOSED');
    });
  }

  /** Work orders of this asset, split open/closed; test records follow their WOs. */
  private loadWorkOrders(assetCode: string): void {
    this.api.getWorkOrders().subscribe(list => {
      const mine = list.filter(w => w.assetCode === assetCode);
      this.workOrdersOpen = mine.filter(w =>
        ['COMPLETED', 'VERIFIED', 'CANCELLED'].indexOf((w.status || '').toUpperCase()) === -1);
      this.workOrdersClosed = mine.filter(w =>
        ['COMPLETED', 'VERIFIED', 'CANCELLED'].indexOf((w.status || '').toUpperCase()) !== -1);
      const numbers = mine.map(w => w.woNumber);
      this.api.getTestRecords().subscribe(all =>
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
    this.partForm = this.emptyPartForm();
    this.partError = '';
    this.partModalOpen = true;
  }

  cancelPart(): void {
    this.partForm = this.emptyPartForm();
    this.partModalOpen = false;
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
    this.api.getPrograms(this.item.id).subscribe(list => this.programs = list);
  }

  saveProgram(): void {
    this.programError = '';
    const payload = {
      ...this.programForm,
      title: (this.programForm.title || '').trim() || null,
      lastDoneDate: this.programForm.lastDoneDate || null,
      nextDueDate: this.programForm.nextDueDate || null
    };
    this.api.createProgram(payload).subscribe(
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
    this.api.updateProgramStatus(p.id, target).subscribe(
      () => this.reloadPrograms(),
      err => { this.error = (err && err.error && err.error.message) || 'Failed to update program status.'; }
    );
  }

  /** Reload the parts list (and their life extensions) after a part is registered. */
  private reloadParts(): void {
    if (this.item == null) { return; }
    const id = this.item.id;
    this.api.getParts(id).subscribe(list => this.parts = list);
    this.api.getLifeExtensions(undefined, id).subscribe(list => this.lifeExtensions = list);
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
    this.api.createPart(payload).subscribe(
      () => { this.cancelPart(); this.reloadParts(); },
      err => { this.partError = (err && err.error && err.error.message) || 'Failed to register part.'; }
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
    this.api.getParts(donorId).subscribe(list => this.donorParts = list);
  }

  /** Reload the cannibalizations list after one is recorded. */
  private reloadCannibalizations(): void {
    if (this.item == null) { return; }
    this.api.getCannibalizations(this.item.id).subscribe(list => this.cannibalizations = list);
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
    this.api.createCannibalization(payload).subscribe(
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
      case 'SERVICEABLE': case 'ACTIVE': return 'badge-success';
      case 'AOG': case 'UNSERVICEABLE': return 'badge-danger';
      case 'MAINTENANCE': return 'badge-warning';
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
