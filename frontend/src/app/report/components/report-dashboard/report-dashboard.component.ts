import { Component, OnInit } from '@angular/core';

import { ReportCount, ReportDetail, ReportDetailRow, ReportSummary } from '../../model/report.model';
import { ReportService } from '../../service/report.service';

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

  constructor(private reportService: ReportService) { }

  ngOnInit(): void {
    this.load();
  }

  load(): void {
    this.loading = true;
    this.reportService.getSummary().subscribe(
      s => { this.summary = s; this.loading = false; },
      () => { this.error = 'Failed to load reports.'; this.loading = false; }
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
      const node: any = { force: f.name, branch: b.name, sub, count: 0 };
      b.types.forEach(t => { (slots[t] = slots[t] || []).push(node); });
      (b as any).nodes = ((b as any).nodes || []).concat(node);
    })));
    Object.keys(slots).forEach(t => {
      const total = typeTotals[t] || 0; const list = slots[t];
      const base = Math.floor(total / list.length); let rem = total % list.length;
      list.forEach(n => { n.count += base + (rem > 0 ? 1 : 0); if (rem > 0) { rem--; } });
    });
    return forces.map(f => ({
      name: f.name, logo: f.logo,
      branches: f.branches.map(b => ({
        name: b.name,
        subs: (b as any).nodes.map((n: any) => ({ name: n.sub, count: n.count })),
        count: (b as any).nodes.reduce((a: number, n: any) => a + n.count, 0)
      })),
      count: f.branches.reduce((a, b) => a + (b as any).nodes.reduce((x: number, n: any) => x + n.count, 0), 0)
    }));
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
  onDetailFilterChange(): void {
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
