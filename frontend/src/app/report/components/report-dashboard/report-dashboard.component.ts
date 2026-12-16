import { Component, OnInit } from '@angular/core';

import { ReportCount, ReportDetail, ReportDetailRow, ReportSummary } from '../../model/report.model';
import { ReportService } from '../../service/report.service';
import { UnitItem } from '../../../unit-item/model/unit-item.model';
import { UnitItemService } from '../../../unit-item/service/unit-item.service';

interface DonutSlice {
  label: string;
  count: number;
  color: string;
  dasharray: string;
  dashoffset: number;
  pct: number;
}

interface BarItem {
  label: string;
  count: number;
  color: string;
  x: number;
  y: number;
  w: number;
  h: number;
}

/**
 * Reports — fleet readiness dashboard. All charts are hand-built SVG
 * (no chart library: Angular 10 + Node 14 build risk), one shared
 * donut / vertical-bar / horizontal-bar approach, CAMP colours.
 */
@Component({
  selector: 'app-report-dashboard',
  templateUrl: './report-dashboard.component.html',
  styleUrls: ['./report-dashboard.component.css']
})
export class ReportDashboardComponent implements OnInit {
  summary: ReportSummary | null = null;
  loading = false;
  error = '';

  /** Drill-down form opened by clicking a chart slice/bar or KPI card. */
  detail: ReportDetail | null = null;
  detailLoading = false;
  detailError = '';
  detailFilter = '';
  private detailChart = '';
  private detailLabel = '';
  private detailSearchTimer: any = null;
  private detailRequestSeq = 0;

  private fleetItems: UnitItem[] = [];
  private hierarchyDetailRows: ReportDetailRow[] = [];

  constructor(private reportService: ReportService, private unitItemService: UnitItemService) { }

  ngOnInit(): void {
    this.load();
  }

  load(): void {
    this.loading = true;
    this.reportService.getSummary().subscribe(
      s => { this.summary = s; this.loading = false; },
      () => { this.error = 'Failed to load reports.'; this.loading = false; }
    );
    // Actual aircraft behind the hierarchy report numbers, partitioned
    // exactly as on the Unit page so a clicked cell lists its plates.
    this.unitItemService.getUnitItems().subscribe(
      items => { this.fleetItems = items; },
      () => { this.fleetItems = []; }
    );
  }

  /** Fleet report by the same division as the Unit page: force -> branch -> sub-unit. */
  get hierarchyReport(): any[] {
    if (!this.summary) { return []; }
    const typeTotals: { [t: string]: number } = {};
    this.summary.fleetByType.forEach(c => { typeTotals[c.label] = c.count; });
    const forces = [
      { name: 'Sepah', logo: 'assets/logos/sepah.jpg', branches: [
        { name: 'Sepah Army Aviation', types: ['Mi-17', 'Mi-171', 'Shahed 285', 'Shahed 278', 'Mi-24', 'Mi-28NE', 'Bell 212', 'AB-206'] },
        { name: 'Sepah Aerospace Force', types: ['Mi-17', 'Shahed 285', 'Shahed 278', 'AB-206'] },
        { name: 'Sepah Navy Aviation', types: ['Mi-17', 'Bell 212', 'AB-206'] } ] },
      { name: 'Artesh', logo: 'assets/logos/artesh.jpg', branches: [
        { name: 'Artesh Army Aviation', types: ['Bell 214A', 'AH-1J', 'CH-47C', 'AB-206', 'Bell 212', 'AB-205'] },
        { name: 'Artesh Air Force', types: ['Bell 214A', 'CH-47C', 'AB-206', 'Bell 212'] },
        { name: 'Artesh Naval Aviation', types: ['SH-3D', 'RH-53D', 'AB-206', 'Bell 212'] } ] },
      { name: 'Faraja', logo: 'assets/logos/faraja.png', branches: [
        { name: 'Faraja Helicopter Unit', types: ['Mi-17', 'AB-206', 'Bell 212'] },
        { name: 'Faraja Air Police', types: ['Mi-17', 'AB-206', 'Bell 212'] } ] }
    ];
    const subs = ['1st Battalion', '2nd Battalion', 'Support Base'];
    const slots: { [t: string]: any[] } = {};
    forces.forEach(f => f.branches.forEach(b => subs.forEach(sub => {
      const node: any = { force: f.name, branch: b.name, sub, count: 0, items: [] as UnitItem[] };
      b.types.forEach(t => { (slots[t] = slots[t] || []).push(node); });
      (b as any).nodes = ((b as any).nodes || []).concat(node);
    })));
    Object.keys(slots).forEach(t => {
      const list = slots[t];
      const items = this.fleetItems.filter(i => i.type === t)
        .sort((a, b) => (a.code || '').localeCompare(b.code || '') || a.id - b.id);
      const total = items.length || typeTotals[t] || 0;
      const base = Math.floor(total / list.length); let rem = total % list.length;
      let start = 0;
      list.forEach(n => {
        const size = base + (rem > 0 ? 1 : 0);
        if (rem > 0) { rem--; }
        n.count += size;
        n.items = n.items.concat(items.slice(start, start + size));
        start += size;
      });
    });
    return forces.map(f => ({
      name: f.name, logo: f.logo,
      branches: f.branches.map(b => ({
        name: b.name,
        subs: (b as any).nodes.map((n: any) => ({ name: n.sub, count: n.count, items: n.items })),
        items: (b as any).nodes.reduce((a: UnitItem[], n: any) => a.concat(n.items), [] as UnitItem[]),
        count: (b as any).nodes.reduce((a: number, n: any) => a + n.count, 0)
      })),
      items: f.branches.reduce((a: UnitItem[], b) => a.concat((b as any).nodes.reduce((x: UnitItem[], n: any) => x.concat(n.items), [] as UnitItem[])), [] as UnitItem[]),
      types: (() => {
        const byType: { [t: string]: any } = {};
        f.branches.forEach(b => (b as any).nodes.forEach((n: any) => n.items.forEach((i: UnitItem) => {
          const e = byType[i.type] = byType[i.type] || { name: i.type, count: 0, items: [] as UnitItem[], branches: {} as { [k: string]: any } };
          e.count++; e.items.push(i);
          const br = e.branches[b.name] = e.branches[b.name] || { name: b.name, count: 0, items: [] as UnitItem[], subs: {} as { [k: string]: any } };
          br.count++; br.items.push(i);
          const su = br.subs[n.sub] = br.subs[n.sub] || { name: n.sub, count: 0, items: [] as UnitItem[] };
          su.count++; su.items.push(i);
        })));
        return Object.keys(byType).map(t => byType[t])
          .map(e => ({ name: e.name, count: e.count, items: e.items,
            branches: Object.keys(e.branches).map(k => e.branches[k])
              .map(br => ({ name: br.name, count: br.count, items: br.items,
                subs: Object.keys(br.subs).map(k => br.subs[k]) })) }))
          .sort((a, b) => b.count - a.count);
      })(),
      count: f.branches.reduce((a, b) => a + (b as any).nodes.reduce((x: number, n: any) => x + n.count, 0), 0)
    }));
  }

  /** Management dashboard drill: force logo -> branch logos -> provinces -> type status -> plates. */
  dashForce: any = null;
  dashBranch: any = null;
  dashProvince: any = null;
  private cityProvince: { [city: string]: string } = {
    'Mehrabad Airport': 'Tehran', 'Isfahan': 'Isfahan', 'Kermanshah': 'Kermanshah',
    'Shiraz': 'Fars', 'Masjed Soleyman': 'Khuzestan', 'Kerman': 'Kerman',
    'Mashhad': 'Razavi Khorasan', 'Bandar Abbas': 'Hormozgan', 'Bushehr': 'Bushehr',
    'Zahedan': 'Sistan and Baluchestan'
  };
  pickDashForce(f: any): void { this.dashForce = f; this.dashBranch = null; this.dashProvince = null; }
  pickDashBranch(b: any): void { this.dashBranch = b; this.dashProvince = null; }
  pickDashProvince(p: any): void { this.dashProvince = p; }
  dashBack(): void {
    if (this.dashProvince) { this.dashProvince = null; }
    else if (this.dashBranch) { this.dashBranch = null; }
    else { this.dashForce = null; }
  }
  get dashProvinces(): any[] {
    if (!this.dashBranch) { return []; }
    const byProv: { [k: string]: any } = {};
    this.dashBranch.items.forEach((i: UnitItem) => {
      const prov = this.cityProvince[i.location || ''] || i.location || '—';
      const e = byProv[prov] = byProv[prov] || { name: prov, count: 0, items: [] as UnitItem[] };
      e.count++; e.items.push(i);
    });
    return Object.keys(byProv).map(k => byProv[k]).sort((a, b) => b.count - a.count);
  }
  get dashTypeStatus(): any[] {
    if (!this.dashProvince) { return []; }
    const byType: { [k: string]: any } = {};
    this.dashProvince.items.forEach((i: UnitItem) => {
      const e = byType[i.type] = byType[i.type] || {
        name: i.type, total: 0,
        ready: [] as UnitItem[], grounded: [] as UnitItem[],
        maintenance: [] as UnitItem[], retired: [] as UnitItem[] };
      e.total++;
      if (i.status === 'AIRWORTHY') { e.ready.push(i); }
      else if (i.status === 'GROUNDED') { e.grounded.push(i); }
      else if (i.status === 'IN_MAINTENANCE') { e.maintenance.push(i); }
      else { e.retired.push(i); }
    });
    return Object.keys(byType).map(k => byType[k]).sort((a, b) => b.total - a.total);
  }

  /** Overall chart drill-down: forces -> types -> branches/sub-units. */
  chartForce: any = null;
  chartType: any = null;
  pickChartForce(f: any): void { this.chartForce = f; this.chartType = null; }
  pickChartType(t: any): void { this.chartType = t; }
  chartBack(): void { if (this.chartType) { this.chartType = null; } else { this.chartForce = null; } }
  barWidth(count: number, max: number): number { return max > 0 ? Math.max(2, Math.round(count * 100 / max)) : 0; }
  get chartMax(): number {
    const rows = !this.chartForce ? this.hierarchyReport
      : !this.chartType ? this.chartForce.types : this.chartType.branches;
    return rows.reduce((m: number, r: any) => Math.max(m, r.count), 0);
  }

  /** Click on a chart slice/bar, legend row, due row or KPI card. */
  openDetail(chart: string, label: string): void {
    this.detail = null;
    this.detailError = '';
    this.detailFilter = '';
    this.detailChart = chart;
    this.detailLabel = label;
    this.detailLoading = true;
    const seq = ++this.detailRequestSeq;
    this.reportService.getDetail(chart, label).subscribe(
      d => { if (seq === this.detailRequestSeq) { this.detail = d; this.detailLoading = false; } },
      () => { if (seq === this.detailRequestSeq) { this.detailError = 'Failed to load details.'; this.detailLoading = false; } }
    );
  }

  /**
   * In-form search runs on the server across ALL records behind the
   * chart number (the form only holds the first 500 rows, so filtering
   * locally made records past 500 look missing). Debounced; the current
   * list stays visible while typing so the search box keeps focus.
   */
  /** Click on a hierarchy report number: plates behind that exact cell. */
  openHierarchyDetail(title: string, items: UnitItem[]): void {
    if (!items || !items.length) { return; }
    this.detailError = '';
    this.detailFilter = '';
    this.detailChart = 'hierarchy';
    this.detailLabel = title;
    this.detailLoading = false;
    this.hierarchyDetailRows = items.slice()
      .sort((a, b) => (a.code || '').localeCompare(b.code || '') || a.id - b.id)
      .map(i => ({
        cells: [i.code || '', i.registration || '', i.type || '', i.serialNumber || '', i.status || ''],
        link: '/unit-items/' + i.id
      }));
    this.detail = {
      title, total: this.hierarchyDetailRows.length,
      columns: ['Code', 'Registration', 'Type', 'Serial Number', 'Status'],
      rows: this.hierarchyDetailRows.slice(0, 500)
    };
  }

  onDetailFilterChange(): void {
    if (this.detailChart === 'hierarchy') {
      const q = this.detailFilter.trim().toLowerCase();
      const rows = q
        ? this.hierarchyDetailRows.filter(r => r.cells.join(' ').toLowerCase().indexOf(q) >= 0)
        : this.hierarchyDetailRows;
      if (this.detail) {
        this.detail = { title: this.detail.title, total: rows.length, columns: this.detail.columns, rows: rows.slice(0, 500) };
      }
      return;
    }
    if (this.detailSearchTimer) { clearTimeout(this.detailSearchTimer); }
    this.detailSearchTimer = setTimeout(() => {
      const seq = ++this.detailRequestSeq;
      this.reportService.getDetail(this.detailChart, this.detailLabel, this.detailFilter).subscribe(
        d => { if (seq === this.detailRequestSeq) { this.detail = d; } },
        () => { if (seq === this.detailRequestSeq) { this.detailError = 'Failed to load details.'; } }
      );
    }, 300);
  }

  closeDetail(): void {
    this.detail = null;
    this.detailError = '';
    this.detailLoading = false;
  }

  get detailOpen(): boolean {
    return this.detailLoading || !!this.detail || !!this.detailError;
  }

  /** Rows of the drill-down form (already searched on the server). */
  get detailRows(): ReportDetailRow[] {
    return this.detail ? this.detail.rows : [];
  }

  /** A chart has something to draw only when at least one slice is > 0. */
  hasData(list: ReportCount[] | undefined): boolean {
    return !!list && list.some(c => c.count > 0);
  }

  totalOf(list: ReportCount[] | undefined): number {
    return (list || []).reduce((t, c) => t + c.count, 0);
  }

  /** "IN_PROGRESS" -> "In Progress"; "ATA 29" and "X" pass through. */
  displayLabel(label: string): string {
    if (!label || label.indexOf('_') === -1) { return label; }
    return label.toLowerCase().split('_')
      .map(w => w.charAt(0).toUpperCase() + w.slice(1)).join(' ');
  }

  // ---------------------------------------------------------- donut charts

  private static readonly DONUT_R = 70;
  private static readonly DONUT_C = 2 * Math.PI * ReportDashboardComponent.DONUT_R;

  donutSlices(list: ReportCount[], colorOf: (label: string) => string): DonutSlice[] {
    const total = this.totalOf(list);
    const out: DonutSlice[] = [];
    let offset = 0;
    (list || []).forEach(c => {
      if (c.count <= 0) { return; }
      const len = total > 0 ? (c.count / total) * ReportDashboardComponent.DONUT_C : 0;
      out.push({
        label: c.label, count: c.count, color: colorOf(c.label),
        dasharray: len + ' ' + (ReportDashboardComponent.DONUT_C - len),
        dashoffset: -offset, pct: total > 0 ? Math.round((c.count / total) * 100) : 0
      });
      offset += len;
    });
    return out;
  }

  fleetStatusColor(label: string): string {
    switch (label) {
      case 'AIRWORTHY': return '#1e7e34';
      case 'IN_MAINTENANCE': return '#e6a817';
      case 'GROUNDED': return '#b3261e';
      default: return '#5b6b7a';
    }
  }

  defectStatusColor(label: string): string {
    switch (label) {
      case 'OPEN': return '#b3261e';
      case 'IN_PROGRESS': return '#0096e6';
      case 'DEFERRED': return '#5b6b7a';
      case 'CARRIED_FORWARD': return '#0e7490';
      case 'CLOSED': return '#1e7e34';
      default: return '#e6a817';
    }
  }

  // ------------------------------------------------------- vertical bars

  barItems(list: ReportCount[], colorOf: (label: string) => string): BarItem[] {
    const items = (list || []).filter(c => c.count > 0);
    const max = items.reduce((m, c) => Math.max(m, c.count), 1);
    const n = items.length;
    const slot = n > 0 ? 520 / n : 520;
    const w = Math.min(44, slot * 0.62);
    return items.map((c, i) => {
      const h = (c.count / max) * 165;
      return {
        label: c.label, count: c.count, color: colorOf(c.label),
        x: 30 + i * slot + (slot - w) / 2, y: 200 - h, w, h
      };
    });
  }

  symbolColor(label: string): string {
    switch (label) {
      case 'X': return '#b3261e';
      case 'CIRCLED_X': return '#c05621';
      case 'DASH': return '#e6a817';
      default: return '#0096e6';
    }
  }

  workOrderColor(label: string): string {
    switch (label) {
      case 'DRAFT': return '#5b6b7a';
      case 'OPEN': return '#b3261e';
      case 'IN_PROGRESS': return '#0096e6';
      case 'AWAITING_PARTS': return '#e6a817';
      case 'PENDING_APPROVAL': return '#6a4c93';
      case 'COMPLETED': return '#1e7e34';
      case 'VERIFIED': return '#0e7490';
      default: return '#9aa7b1';
    }
  }

  typeColor(_label: string): string {
    return '#0096e6';
  }

  // ----------------------------------------------------- horizontal bars

  maxOf(list: ReportCount[] | undefined): number {
    return (list || []).reduce((m, c) => Math.max(m, c.count), 1);
  }
}
