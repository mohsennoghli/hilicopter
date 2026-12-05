import { Component, OnInit, OnDestroy } from '@angular/core';
import { Router } from '@angular/router';
import { Subject, forkJoin, of } from 'rxjs';
import { catchError, debounceTime, distinctUntilChanged, switchMap, takeUntil } from 'rxjs/operators';

import { ApiService, Inspection, MaintenanceProgram, PartItem, UnitItem, WorkOrder } from '../api.service';

@Component({
  selector: 'app-unit-item-list',
  templateUrl: './unit-item-list.component.html',
  styleUrls: ['./unit-item-list.component.css']
})
export class UnitItemListComponent implements OnInit, OnDestroy {
  items: UnitItem[] = [];
  loading = false;
  error = '';
  searchText = '';
  /** Fleet KPI strip (CAMP AHM dashboard cards), computed from real API data. */
  kpiTotal = 0;
  kpiOpenDefects = 0;
  kpiOverdueInspections = 0;
  kpiWorkOrdersInProgress = 0;
  kpiPartsNearLimit = 0;
  kpiLoaded = false;
  private search$ = new Subject<string>();
  private destroy$ = new Subject<void>();

  constructor(private api: ApiService, private router: Router) { }

  ngOnInit(): void {
    this.loadAll();
    this.search$.pipe(
      debounceTime(400),
      distinctUntilChanged(),
      switchMap(q => q.trim()
        ? this.api.searchUnitItems(q.trim())
        : this.api.getUnitItems()),
      takeUntil(this.destroy$)
    ).subscribe(
      items => { this.items = items; this.loading = false; this.computeKpis(); },
      () => { this.error = 'Failed to load unit items.'; this.loading = false; }
    );
  }

  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
  }

  onSearchInput(): void {
    this.loading = true;
    this.search$.next(this.searchText);
  }

  onSearchClick(): void {
    this.loading = true;
    this.search$.next(this.searchText);
  }

  loadAll(): void {
    this.loading = true;
    this.api.getUnitItems().subscribe(
      items => { this.items = items; this.loading = false; this.computeKpis(); },
      () => { this.error = 'Failed to load unit items.'; this.loading = false; }
    );
  }

  openDetail(item: UnitItem): void {
    this.router.navigate(['/unit-items', item.id]);
  }

  /** Photo for the asset type; all seed assets are UH-60s for now. */
  imageFor(item: UnitItem): string {
    return 'assets/images/uh-60l.jpg';
  }

  statusClass(status: string): string {
    switch ((status || '').toUpperCase()) {
      case 'SERVICEABLE': case 'ACTIVE': return 'badge-success';
      case 'AOG': case 'UNSERVICEABLE': return 'badge-danger';
      case 'MAINTENANCE': return 'badge-warning';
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

  private computeKpis(): void {
    this.kpiTotal = this.items.length;
    this.kpiOpenDefects = this.items.reduce((n, i) => n + (i.openDefects || 0), 0);
    this.kpiLoaded = false;
    this.kpiOverdueInspections = 0;
    this.kpiWorkOrdersInProgress = 0;
    this.kpiPartsNearLimit = 0;
    if (!this.items.length) { this.kpiLoaded = true; return; }

    const perAsset = this.items.map(item => forkJoin({
      inspections: this.api.getInspections(item.id).pipe(catchError(() => of([] as Inspection[]))),
      programs: this.api.getPrograms(item.id).pipe(catchError(() => of([] as MaintenanceProgram[]))),
      parts: this.api.getParts(item.id).pipe(catchError(() => of([] as PartItem[])))
    }));
    forkJoin(perAsset).pipe(takeUntil(this.destroy$)).subscribe(
      results => {
        this.kpiOverdueInspections = results.reduce((n, r) =>
          n + r.inspections.filter(i => this.norm(i.status) === 'OVERDUE').length, 0);
        this.kpiPartsNearLimit = results.reduce((n, r) =>
          n + r.parts.filter(p => this.partNearLimit(p)).length, 0);
        this.kpiLoaded = true;
      },
      () => { this.kpiLoaded = true; }
    );
    this.api.getWorkOrders().pipe(takeUntil(this.destroy$)).subscribe(
      (list: WorkOrder[]) => {
        this.kpiWorkOrdersInProgress = list.filter(w => this.norm(w.status) === 'INPROGRESS').length;
      },
      () => { this.kpiWorkOrdersInProgress = 0; }
    );
  }
}
