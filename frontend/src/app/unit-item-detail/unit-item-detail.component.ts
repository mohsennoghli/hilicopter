import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';

import { ActivityCard, AdSbRecord, ApiService, Assembly, HistoryRecord, Inspection, LogbookEntry, MaintenanceProgram, Modification, MostSerious, PartItem, UnitItemDetail } from '../api.service';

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
  loading = false;
  error = '';
  activeTab: 'logbook' | 'history' = 'logbook';

  constructor(private route: ActivatedRoute, private api: ApiService) { }

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.loading = true;
    this.api.getUnitItem(id).subscribe(
      item => { this.item = item; this.loading = false; },
      () => { this.error = 'Failed to load asset.'; this.loading = false; }
    );
    this.api.getLogbook(id).subscribe(entries => this.logbook = entries);
    this.api.getHistory(id).subscribe(records => this.history = records);
    this.api.getPrograms(id).subscribe(list => this.programs = list);
    this.api.getInspections(id).subscribe(list => this.inspections = list);
    this.api.getModifications(id).subscribe(list => this.modifications = list);
    this.api.getDirectives(id).subscribe(list => this.directives = list);
    this.api.getActivityCards().subscribe(list => this.activityCards = list);
    this.api.getMostSerious(id).subscribe(s => this.mostSerious = s);
    this.api.getParts(id).subscribe(list => this.parts = list);
  }

  /** Title of the activity card a program (-16) comes from. */
  cardTitle(activityCardId: number): string {
    const card = this.activityCards.find(c => c.id === activityCardId);
    return card ? card.taskNumber + ' — ' + card.title : '';
  }

  /** Photo for the asset type; all seed assets are UH-60s for now. */
  imageFor(item: { type: string }): string {
    return 'assets/images/uh-60l.jpg';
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

  setTab(tab: 'logbook' | 'history'): void {
    this.activeTab = tab;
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
      default: return 'pill-neutral';
    }
  }
}
