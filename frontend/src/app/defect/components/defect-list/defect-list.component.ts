import { Component, OnInit } from '@angular/core';

import { Defect, RecurringDefect } from '../../model/defect.model';
import { DefectService } from '../../service/defect.service';

@Component({
  selector: 'app-defect-list',
  templateUrl: './defect-list.component.html',
  styleUrls: ['./defect-list.component.css']
})
export class DefectListComponent implements OnInit {
  defects: Defect[] = [];
  recurring: RecurringDefect[] = [];
  /** Pagination over the defects grid (page size 20 by default). */
  page = 1;
  pageSize = 20;
  loading = false;
  error = '';

  constructor(private defectService: DefectService) { }

  ngOnInit(): void {
    this.loading = true;
    this.defectService.getDefects().subscribe(
      list => { this.defects = list; this.page = 1; this.loading = false; },
      () => { this.error = 'Failed to load defects.'; this.loading = false; }
    );
    this.defectService.getRecurringDefects().subscribe(list => this.recurring = list);
  }

  /** Current page of the defects grid. */
  get pagedDefects(): Defect[] {
    return this.defects.slice((this.page - 1) * this.pageSize, this.page * this.pageSize);
  }

  onPageChange(p: number): void { this.page = p; }

  onPageSizeChange(size: number): void { this.pageSize = size; this.page = 1; }

  statusClass(status: string): string {
    switch ((status || '').toUpperCase()) {
      case 'OPEN': return 'badge-danger';
      case 'IN PROGRESS': return 'badge-warning';
      case 'CLOSED': case 'RESOLVED': return 'badge-success';
      case 'CARRIED FORWARD': return 'badge-info';
      case 'IN_14': return 'badge-warning';
      default: return '';
    }
  }

  /**
   * Status-symbol pill (CAMP status language): X grounds the aircraft
   * (pink "Overdue"), circled X / dash need action (yellow "Update"),
   * diagonal is a known non-urgent fault (neutral).
   */
  symbolClass(symbol: string): string {
    switch ((symbol || '').toUpperCase().replace(/[_\s]/g, '')) {
      case 'X': return 'pill-overdue';
      case 'CIRCLEDX': case 'DASH': return 'pill-update';
      case 'DIAGONAL': return 'pill-neutral';
      default: return 'pill-neutral';
    }
  }

  /** CAMP red left border: a grounding (X) defect needs attention. */
  attentionRow(d: Defect): boolean {
    return (d.statusSymbol || '').toUpperCase().replace(/[_\s]/g, '') === 'X';
  }

  private norm(s: string | null | undefined): string {
    return (s || '').toUpperCase().replace(/[_\s]/g, '');
  }

  openCount(): number {
    return this.defects.filter(d => ['OPEN', 'INPROGRESS'].indexOf(this.norm(d.status)) !== -1).length;
  }

  groundingCount(): number {
    return this.defects.filter(d => this.norm(d.statusSymbol) === 'X').length;
  }

  deferredCount(): number {
    return this.defects.filter(d =>
      ['DEFERRED', 'IN14', 'CARRIEDFORWARD'].indexOf(this.norm(d.status)) !== -1).length;
  }
}
