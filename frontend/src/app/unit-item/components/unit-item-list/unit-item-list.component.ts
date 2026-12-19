import { Component, OnInit, OnDestroy } from '@angular/core';
import { Router } from '@angular/router';
import { Subject, forkJoin, of } from 'rxjs';
import { catchError, takeUntil } from 'rxjs/operators';

import { AssetRequest, UnitItem, UnitItemImportResult } from '../../model/unit-item.model';
import { WorkOrder } from '../../../work-order/model/work-order.model';
import { Inspection } from '../../../program/model/program.model';
import { PartItem } from '../../../component/model/component.model';
import { UnitItemService } from '../../service/unit-item.service';
import { WorkOrderService } from '../../../work-order/service/work-order.service';
import { ProgramService } from '../../../program/service/program.service';
import { ComponentService } from '../../../component/service/component.service';
import { ReportDetail, ReportDetailRow } from '../../../report/model/report.model';
import { ReportService } from '../../../report/service/report.service';
import { photoForType } from '../../type-photos';
import { AircraftTypeOption, aircraftTypeLabel, aircraftTypeOptions,
  fallbackAircraftTypeOptions } from '../../../shared/aircraft-type-options';
import { FA_TRANSLATIONS } from '../../../shared/i18n/translations';

@Component({
  selector: 'app-unit-item-list',
  templateUrl: './unit-item-list.component.html',
  styleUrls: ['./unit-item-list.component.css']
})
export class UnitItemListComponent implements OnInit, OnDestroy {
  /** Full fleet list — the KPI strip is fleet-wide, so it reads this. */
  allItems: UnitItem[] = [];
  /** Filtered view shown in the table. */
  items: UnitItem[] = [];
  /** Pagination over the filtered list (page size 20 by default). */
  page = 1;
  pageSize = 20;
  loading = false;
  error = '';
  /** Search criteria of the main form: one field per value. */
  filterUnit = '';
  filterLocation = '';
  filterCode = '';
  filterType = '';
  filterSerial = '';
  filterRegistration = '';
  filterStatus = '';
  /**
   * New-asset type dropdown: the types of the central registry
   * (name + Modreska code), so a type defined in the «Aircraft
   * Types & Parts Bank» form can be picked here at once. The
   * built-in 14 fleet types stay as the fallback until the
   * registry loads (and if it cannot be loaded).
   */
  assetTypes: AircraftTypeOption[] = fallbackAircraftTypeOptions();
  typeLabel(option: AircraftTypeOption): string { return aircraftTypeLabel(option); }
  assetStatuses = ['AIRWORTHY', 'GROUNDED', 'IN_MAINTENANCE', 'RETIRED'];
  /** True while the new-asset form is open as a modal dialog. */
  assetModalOpen = false;
  /** Save error of the new-asset form; shown inside the modal only. */
  assetError = '';
  assetForm: Partial<AssetRequest> = this.emptyAssetForm();
  /** Id of the helicopter being edited; null while registering a new one. */
  editingAssetId: number | null = null;
  /** Excel import: the last import result, shown in the results panel. */
  importResult: UnitItemImportResult | null = null;
  importLoading = false;
  importError = '';
  /**
   * KPI cards (CAMP AHM strip): counts over the selected hierarchy
   * scope, from raw fleet-wide lists loaded once per refresh and
   * counted client-side, so drilling the hierarchy never fires
   * per-aircraft requests.
   */
  private allInspections: Inspection[] = [];
  private lifeLimitedParts: PartItem[] = [];
  private allWorkOrders: WorkOrder[] = [];
  kpiLoaded = false;

  get kpiTotal(): number { return this.scopedItems.length; }
  get kpiOpenDefects(): number {
    return this.scopedItems.reduce((n, i) => n + (i.openDefects || 0), 0);
  }
  get kpiOverdueInspections(): number {
    const ids = new Set(this.scopedItems.map(i => i.id));
    return this.allInspections.filter(i => ids.has(i.assetId) && this.norm(i.status) === 'OVERDUE').length;
  }
  get kpiWorkOrdersInProgress(): number {
    const codes = new Set(this.scopedItems.map(i => i.code));
    return this.allWorkOrders.filter(w => codes.has(w.assetCode) && this.norm(w.status) === 'INPROGRESS').length;
  }
  get kpiPartsNearLimit(): number {
    const ids = new Set(this.scopedItems.map(i => i.id));
    return this.lifeLimitedParts.filter(p => p.assetId != null && ids.has(p.assetId) && this.partNearLimit(p)).length;
  }
  private destroy$ = new Subject<void>();

  /**
   * Unit hierarchy drill-down: Force -> Category -> Subcategory ->
   * Type -> Plates (aircraft). Structure is organisational sample data;
   * types and plates come from the real fleet list.
   */
  /**
   * Helicopter branches (رده‌های بالگردی) under each force, with the
   * sample types of that branch by role: sea types (SH-3D, RH-53D)
   * only under Artesh Naval Aviation, Shahed/Mi-24/Mi-28NE only under
   * Sepah, AH-1J/CH-47C/AB-205 only under Artesh, and no attack or
   * heavy types under Faraja. Sample assignment until the real unit
   * of each aircraft is given.
   */
  forces = [
    { name: 'Sepah', logo: 'assets/logos/sepah.jpg', branches: [
      { name: 'Sepah Army Aviation', types: ['Mi-17', 'Mi-171', 'Shahed 285', 'Shahed 278', 'Mi-24', 'Mi-28NE', 'Bell 212', 'AB-206'] },
      { name: 'Sepah Aerospace Force', types: ['Mi-17', 'Shahed 285', 'Shahed 278', 'AB-206'] },
      { name: 'Sepah Navy Aviation', types: ['Mi-17', 'Bell 212', 'AB-206'] }
    ] },
    { name: 'Artesh', logo: 'assets/logos/artesh.jpg', branches: [
      { name: 'Artesh Army Aviation', types: ['Bell 214A', 'AH-1J', 'CH-47C', 'AB-206', 'Bell 212', 'AB-205'] },
      { name: 'Artesh Air Force', types: ['Bell 214A', 'CH-47C', 'AB-206', 'Bell 212'] },
      { name: 'Artesh Naval Aviation', types: ['SH-3D', 'RH-53D', 'AB-206', 'Bell 212'] }
    ] },
    { name: 'Faraja', logo: 'assets/logos/faraja.png', branches: [
      { name: 'Faraja Helicopter Unit', types: ['Mi-17', 'AB-206', 'Bell 212'] },
      { name: 'Faraja Air Police', types: ['Mi-17', 'AB-206', 'Bell 212'] }
    ] }
  ].map(force => ({
    name: force.name,
    logo: force.logo,
    categories: force.branches.map(branch => ({
      name: branch.name,
      logo: force.logo,
      subs: ['1st Battalion', '2nd Battalion', 'Support Base'].map(sub => ({ name: sub, logo: force.logo, types: branch.types.slice() }))
    }))
  }));
  selForce: any = null;
  selCategory: any = null;
  selSub: any = null;
  selType = '';

  get hierarchyStep(): number {
    if (!this.selForce) { return 1; }
    if (!this.selCategory) { return 2; }
    if (!this.selSub) { return 3; }
    if (!this.selType) { return 4; }
    return 5;
  }

  pickForce(f: any): void { this.selForce = f; this.selCategory = null; this.selSub = null; this.selType = ''; this.syncTypeFilter(); }
  pickCategory(c: any): void { this.selCategory = c; this.selSub = null; this.selType = ''; this.syncTypeFilter(); }
  pickSub(su: any): void { this.selSub = su; this.selType = ''; this.syncTypeFilter(); }
  pickType(t: string): void { this.selType = t; this.syncTypeFilter(); }
  hierarchyBack(): void {
    if (this.selType) { this.selType = ''; }
    else if (this.selSub) { this.selSub = null; }
    else if (this.selCategory) { this.selCategory = null; }
    else { this.selForce = null; }
    this.syncTypeFilter();
  }
  hierarchyReset(): void { this.selForce = null; this.selCategory = null; this.selSub = null; this.selType = ''; this.syncTypeFilter(); }

  /**
   * Clicking a type in the hierarchy filters the helicopter list
   * below to that type only (shown in the Type search field, so it
   * can be cleared or changed there); leaving the type step clears
   * the filter again.
   */
  private syncTypeFilter(): void {
    this.filterType = this.selType;
    this.filterUnit = '';
    this.filterLocation = '';
    this.applyFilter();
  }

  /**
   * Sample organisational assignment of the real fleet: a type that
   * appears under several subcategories has its aircraft divided
   * between them (contiguous code ranges, as evenly as possible), so
   * every aircraft sits under exactly one subcategory and the counts
   * at every level add up to the fleet total. Replaced by a real
   * unit assignment in the database once the organisation names and
   * each aircraft's unit are given.
   */
  private hierarchyCacheItems: UnitItem[] | null = null;
  private hierarchyPlates = new Map<any, { [type: string]: UnitItem[] }>();
  /** Organisational path (force, branch, sub-unit) of each aircraft. */
  private unitPathByAssetId = new Map<number, string[]>();

  private ensureHierarchyPlates(): void {
    if (this.hierarchyCacheItems === this.allItems) { return; }
    this.hierarchyCacheItems = this.allItems;
    this.hierarchyPlates.clear();
    const slotsByType = new Map<string, any[]>();
    this.forces.forEach(f => f.categories.forEach(c => c.subs.forEach(su => {
      this.hierarchyPlates.set(su, {});
      su.types.forEach(t => {
        if (!slotsByType.has(t)) { slotsByType.set(t, []); }
        slotsByType.get(t).push(su);
      });
    })));
    slotsByType.forEach((subs, type) => {
      const items = this.allItems.filter(i => i.type === type)
        .sort((a, b) => (a.code || '').localeCompare(b.code || '') || a.id - b.id);
      const base = Math.floor(items.length / subs.length);
      let remainder = items.length % subs.length;
      let start = 0;
      subs.forEach(su => {
        const size = base + (remainder > 0 ? 1 : 0);
        if (remainder > 0) { remainder--; }
        this.hierarchyPlates.get(su)[type] = items.slice(start, start + size);
        start += size;
      });
    });
    this.unitPathByAssetId.clear();
    this.forces.forEach(f => f.categories.forEach(c => c.subs.forEach(su => {
      su.types.forEach(t => (this.hierarchyPlates.get(su)[t] || []).forEach(i =>
        this.unitPathByAssetId.set(i.id, [f.name, c.name, su.name])));
    })));
  }

  /** Lowercase + Arabic/Persian letter normalisation for unit search. */
  private normFa(s: string): string {
    // Spaces and ZWNJ are dropped so «مسجد سلیمان» finds «مسجدسلیمان».
    return s.toLowerCase().replace(/ي/g, 'ی').replace(/ك/g, 'ک')
      .replace(/[\s\u200c]+/g, '');
  }

  /**
   * Unit search: the query matches any level of the aircraft's
   * organisational path (force, branch or sub-unit), in English or
   * Persian — e.g. "Sepah", «سپاه», «هوانیروز ارتش», «گردان یکم».
   */
  private matchesUnit(item: UnitItem, q: string): boolean {
    const path = this.unitPathByAssetId.get(item.id) || [];
    return path.some(name =>
      this.normFa(name).indexOf(q) !== -1 ||
      this.normFa(FA_TRANSLATIONS[name] || '').indexOf(q) !== -1);
  }

  /**
   * Location search: the query matches the helicopter's home base
   * in English or Persian — e.g. "Isfahan", «اصفهان»,
   * «مسجدسلیمان», «فرودگاه مهراباد».
   */
  private matchesLocation(item: UnitItem, q: string): boolean {
    const loc = item.location || '';
    return this.normFa(loc).indexOf(q) !== -1 ||
      this.normFa(FA_TRANSLATIONS[loc] || '').indexOf(q) !== -1;
  }

  private subTypePlates(su: any, t: string): UnitItem[] {
    this.ensureHierarchyPlates();
    const byType = this.hierarchyPlates.get(su);
    return (byType && byType[t]) || [];
  }

  subCount(su: any): number {
    return su.types.reduce((n: number, t: string) => n + this.subTypePlates(su, t).length, 0);
  }
  categoryCount(c: any): number {
    return c.subs.reduce((n: number, su: any) => n + this.subCount(su), 0);
  }
  forceCount(f: any): number {
    return f.categories.reduce((n: number, c: any) => n + this.categoryCount(c), 0);
  }

  /**
   * Types listed after a subcategory: only the branch types that
   * actually have plates in that subcategory. Rare types (e.g.
   * Mi-28NE, 2 aircraft over 3 subcategories) are missing from some
   * subcategories; listing them there led to an empty plates page.
   * Before the fleet loads, list every branch type so the step is
   * not blank.
   */
  get subTypes(): string[] {
    if (!this.selSub) { return []; }
    if (!this.allItems.length) { return this.selSub.types; }
    return this.selSub.types.filter((t: string) => this.typeCount(t) > 0);
  }
  /** Photo shown on the type card, centred like the force logos. */
  typePhoto(t: string): string { return photoForType(t); }
  typeCount(t: string): number { return this.selSub ? this.subTypePlates(this.selSub, t).length : 0; }

  private subItems(su: any): UnitItem[] {
    return su.types.reduce((acc: UnitItem[], t: string) => acc.concat(this.subTypePlates(su, t)), []);
  }
  private categoryItems(c: any): UnitItem[] {
    return c.subs.reduce((acc: UnitItem[], su: any) => acc.concat(this.subItems(su)), []);
  }
  private forceItems(f: any): UnitItem[] {
    return f.categories.reduce((acc: UnitItem[], c: any) => acc.concat(this.categoryItems(c)), []);
  }

  /**
   * Aircraft in the current hierarchy selection: the whole fleet
   * before any selection, then the force / branch / sub-unit, and
   * after a type click the sub-unit's aircraft of the chosen type.
   * The KPI cards read this scope at every level; the list below
   * reads it after the type click.
   */
  get scopedItems(): UnitItem[] {
    if (!this.selForce) { return this.allItems; }
    if (!this.selCategory) { return this.forceItems(this.selForce); }
    if (!this.selSub) { return this.categoryItems(this.selCategory); }
    if (!this.selType) { return this.subItems(this.selSub); }
    return this.subTypePlates(this.selSub, this.selType);
  }

  /** Selected hierarchy path, e.g. "Sepah › Sepah Army Aviation › 1st Battalion › Mi-17". */
  get scopeLabel(): string {
    const parts = [this.selForce && this.selForce.name,
      this.selCategory && this.selCategory.name,
      this.selSub && this.selSub.name,
      this.selType].filter(p => !!p);
    return parts.length ? parts.join(' › ') : 'All fleet';
  }

  /** Drill-down form opened by clicking a KPI card on the home page. */
  detail: ReportDetail | null = null;
  detailLoading = false;
  detailError = '';
  detailFilter = '';
  private detailChart = '';
  private detailLabel = '';
  private detailTimer: any = null;

  openKpiDetail(chart: string, label: string): void {
    this.detailChart = chart;
    this.detailLabel = label;
    this.detailFilter = '';
    this.loadDetail('');
  }

  onDetailFilter(): void {
    if (this.detailTimer) { clearTimeout(this.detailTimer); }
    this.detailTimer = setTimeout(() => this.loadDetail(this.detailFilter.trim()), 300);
  }

  private loadDetail(q: string): void {
    this.detailError = '';
    this.detailLoading = true;
    this.reportService.getDetail(this.detailChart, this.detailLabel, q).subscribe(
      d => { this.detail = this.scopeDetail(d); this.detailLoading = false; },
      () => { this.detailError = 'Failed to load details.'; this.detailLoading = false; }
    );
  }

  /**
   * KPI drill-down rows limited to the selected hierarchy scope:
   * a row belongs to the scope when its aircraft link or its
   * aircraft-code cell names an aircraft in the scope.
   */
  private scopeDetail(d: ReportDetail): ReportDetail {
    if (!this.selForce) { return d; }
    const ids = new Set(this.scopedItems.map(i => i.id));
    const codes = new Set(this.scopedItems.map(i => i.code));
    const rows = d.rows.filter(r => {
      const m = r.link ? r.link.match(/^\/unit-items\/(\d+)$/) : null;
      if (m) { return ids.has(Number(m[1])); }
      return r.cells.some(c => codes.has(c));
    });
    return { ...d, title: d.title + ' — ' + this.scopeLabel, total: rows.length, rows };
  }

  closeDetail(): void {
    this.detail = null;
    this.detailError = '';
    this.detailLoading = false;
  }

  get detailOpen(): boolean {
    return this.detailLoading || !!this.detail || !!this.detailError;
  }

  get detailRows(): ReportDetailRow[] {
    return this.detail ? this.detail.rows : [];
  }

  constructor(private router: Router, private unitItemService: UnitItemService, private workOrderService: WorkOrderService, private programService: ProgramService, private componentService: ComponentService, private reportService: ReportService) { }

  ngOnInit(): void {
    this.loadAll();
    this.loadAircraftTypes();
  }

  /** Type dropdown options from the central registry. */
  private loadAircraftTypes(): void {
    this.componentService.getAircraftTypes().subscribe(
      types => {
        if (types && types.length > 0) {
          this.assetTypes = aircraftTypeOptions(types);
          // Keep the new-asset form on a type that exists: after a
          // rename the old default may no longer be in the registry.
          if (this.editingAssetId == null
              && !this.assetTypes.some(t => t.name === this.assetForm.type)) {
            this.assetForm.type = this.assetTypes[0].name;
          }
          this.applyFilter();
        }
      },
      () => { /* Registry unavailable: the fallback list stays. */ }
    );
  }

  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
  }

  /** Multi-field search over the loaded fleet list (fleet is small). */
  applyFilter(): void {
    const code = this.filterCode.trim().toLowerCase();
    const type = this.filterType.trim().toLowerCase();
    // A full type name (e.g. set by clicking a type in the hierarchy)
    // matches exactly, so Mi-17 does not also bring Mi-171; a partial
    // entry typed in the search box still matches as a substring.
    const exactType = this.assetTypes.some(t => t.name.toLowerCase() === type);
    const serial = this.filterSerial.trim().toLowerCase();
    const reg = this.filterRegistration.trim().toLowerCase();
    const status = this.filterStatus;
    const unit = this.normFa(this.filterUnit);
    const location = this.normFa(this.filterLocation);
    if (unit) { this.ensureHierarchyPlates(); }
    // The list reads the hierarchy scope (after a type click: the
    // selected sub-unit and type) and the search fields narrow that
    // set further. A unit or location search instead looks across
    // the whole fleet; navigating the hierarchy clears both (see
    // syncTypeFilter).
    const base = (unit || location) ? this.allItems : this.scopedItems;
    this.items = base.filter(i =>
      (!unit || this.matchesUnit(i, unit)) &&
      (!location || this.matchesLocation(i, location)) &&
      (!code || (i.code || '').toLowerCase().indexOf(code) !== -1) &&
      (!type || (exactType ? (i.type || '').toLowerCase() === type
                           : (i.type || '').toLowerCase().indexOf(type) !== -1)) &&
      (!serial || (i.serialNumber || '').toLowerCase().indexOf(serial) !== -1) &&
      (!reg || (i.registration || '').toLowerCase().indexOf(reg) !== -1) &&
      (!status || (i.status || '') === status));
    this.page = 1;
  }

  clearFilter(): void {
    this.filterUnit = '';
    this.filterLocation = '';
    this.filterCode = '';
    this.filterType = '';
    this.filterSerial = '';
    this.filterRegistration = '';
    this.filterStatus = '';
    this.applyFilter();
  }

  loadAll(): void {
    this.loading = true;
    this.unitItemService.getUnitItems().subscribe(
      items => { this.allItems = items; this.applyFilter(); this.loading = false; this.loadKpiData(); },
      () => { this.error = 'Failed to load unit items.'; this.loading = false; }
    );
  }

  /** Current page of the filtered list. */
  get pagedItems(): UnitItem[] {
    return this.items.slice((this.page - 1) * this.pageSize, this.page * this.pageSize);
  }

  onPageChange(p: number): void { this.page = p; }

  onPageSizeChange(size: number): void { this.pageSize = size; this.page = 1; }

  emptyAssetForm(): Partial<AssetRequest> {
    return {
      code: '', name: '', type: this.assetTypes[0].name, serialNumber: '', registration: '', location: '',
      status: 'AIRWORTHY', totalHours: 0, totalCycles: 0, nextMaintenanceDue: ''
    };
  }

  startCreateAsset(): void {
    this.editingAssetId = null;
    this.assetForm = this.emptyAssetForm();
    this.assetError = '';
    this.assetModalOpen = true;
  }

  startEditAsset(item: UnitItem): void {
    this.editingAssetId = item.id;
    this.assetForm = {
      code: item.code, name: item.name, type: item.type,
      serialNumber: item.serialNumber, registration: item.registration || '',
      location: item.location || '', status: item.status,
      totalHours: item.totalHours, totalCycles: item.totalCycles,
      nextMaintenanceDue: ''
    };
    this.assetError = '';
    this.assetModalOpen = true;
  }

  cancelAsset(): void {
    this.editingAssetId = null;
    this.assetForm = this.emptyAssetForm();
    this.assetModalOpen = false;
  }

  saveAsset(): void {
    this.assetError = '';
    const payload = {
      ...this.assetForm,
      registration: this.assetForm.registration || null,
      location: this.assetForm.location || null,
      nextMaintenanceDue: this.assetForm.nextMaintenanceDue || null
    };
    const request = this.editingAssetId != null
      ? this.unitItemService.updateAsset(this.editingAssetId, {
          name: this.assetForm.name || '',
          serialNumber: this.assetForm.serialNumber || '',
          registration: this.assetForm.registration || null,
          location: this.assetForm.location || null,
          status: this.assetForm.status
        })
      : this.unitItemService.createAsset(payload);
    request.subscribe(
      () => { this.cancelAsset(); this.loadAll(); },
      err => { this.assetError = (err && err.error && err.error.message) || 'Failed to save asset.'; }
    );
  }

  openDetail(item: UnitItem): void {
    this.router.navigate(['/unit-items', item.id]);
  }

  /** Excel import (.xlsx): posts the file, shows imported count + per-row errors. */
  onImportFileSelected(event: Event): void {
    const input = event.target as HTMLInputElement;
    const file = input.files && input.files.length > 0 ? input.files[0] : null;
    input.value = '';
    if (!file) { return; }
    this.importResult = null;
    this.importError = '';
    this.importLoading = true;
    this.unitItemService.importUnitItems(file).subscribe(
      result => {
        this.importResult = result;
        this.importLoading = false;
        if (result.importedCount > 0) { this.loadAll(); }
      },
      err => {
        this.importError = (err && err.error && err.error.message) || 'Failed to import file.';
        this.importLoading = false;
      }
    );
  }

  closeImportResult(): void {
    this.importResult = null;
    this.importError = '';
  }

  /** Photo for the asset type (Iranian fleet, per-type photo). */
  imageFor(item: UnitItem): string {
    return photoForType(item.type);
  }

  statusClass(status: string): string {
    switch ((status || '').toUpperCase()) {
      case 'SERVICEABLE': case 'ACTIVE': case 'AIRWORTHY': return 'badge-success';
      case 'AOG': case 'UNSERVICEABLE': case 'GROUNDED': return 'badge-danger';
      case 'MAINTENANCE': case 'IN_MAINTENANCE': return 'badge-warning';
      default: return '';
    }
  }

  /** CAMP red left border: the aircraft needs attention (open defects / AOG). */
  attentionRow(item: UnitItem): boolean {
    return (item.openDefects || 0) > 0
      || ['AOG', 'UNSERVICEABLE'].indexOf((item.status || '').toUpperCase()) !== -1;
  }

  private norm(s: string | null | undefined): string {
    return (s || '').toUpperCase().replace(/[_\s]/g, '');
  }

  /** Near-life-limit rule, same as the detail view: ≤10% life (hours/cycles) or ≤30 days. */
  private partNearLimit(p: PartItem): boolean {
    if (!p.lifeLimited) { return false; }
    if (p.lifeLimitHours != null && p.tsnHours != null && p.lifeLimitHours > 0
      && (p.lifeLimitHours - p.tsnHours) / p.lifeLimitHours <= 0.10) { return true; }
    if (p.lifeLimitCycles != null && p.csnCycles != null && p.lifeLimitCycles > 0
      && (p.lifeLimitCycles - p.csnCycles) / p.lifeLimitCycles <= 0.10) { return true; }
    if (p.lifeLimitDate) {
      const today = new Date(); today.setHours(0, 0, 0, 0);
      const due = new Date(p.lifeLimitDate); due.setHours(0, 0, 0, 0);
      if (Math.round((due.getTime() - today.getTime()) / 86400000) <= 30) { return true; }
    }
    return false;
  }

  /** Raw fleet-wide lists behind the KPI cards (counted over the scope). */
  private loadKpiData(): void {
    forkJoin({
      inspections: this.programService.getAllInspections().pipe(catchError(() => of([] as Inspection[]))),
      parts: this.componentService.getLifeLimitedParts().pipe(catchError(() => of([] as PartItem[]))),
      workOrders: this.workOrderService.getWorkOrders().pipe(catchError(() => of([] as WorkOrder[])))
    }).pipe(takeUntil(this.destroy$)).subscribe(r => {
      this.allInspections = r.inspections;
      this.lifeLimitedParts = r.parts;
      this.allWorkOrders = r.workOrders;
      this.kpiLoaded = true;
    });
  }
}
