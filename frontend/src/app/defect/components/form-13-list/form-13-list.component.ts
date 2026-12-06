import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';

import { Form13Record } from '../../model/defect.model';
import { DefectService } from '../../service/defect.service';

/**
 * Global Form -13 grid: every Form 13-2408 record of the fleet in one
 * place, with per-record action buttons (View / Add Defects / Close).
 * The per-asset view lives in the Unit Item detail page (Log Book tab).
 */
@Component({
  selector: 'app-form-13-list',
  templateUrl: './form-13-list.component.html',
  styleUrls: ['./form-13-list.component.css']
})
export class Form13ListComponent implements OnInit {
  records: Form13Record[] = [];
  query = '';
  statusFilter = '';
  page = 1;
  pageSize = 20;
  loading = false;
  error = '';
  closeMessage = '';

  constructor(private router: Router, private defectService: DefectService) { }

  ngOnInit(): void {
    this.load();
  }

  load(): void {
    this.loading = true;
    this.error = '';
    this.defectService.listForm13(this.statusFilter || undefined).subscribe(
      list => { this.records = list || []; this.page = 1; this.loading = false; },
      () => { this.error = 'Failed to load Form 13 records.'; this.loading = false; }
    );
  }

  applyFilter(): void {
    this.page = 1;
  }

  clearFilter(): void {
    this.query = '';
    if (this.statusFilter !== '') {
      this.statusFilter = '';
      this.load();
    }
  }

  get openTotal(): number {
    return this.records.filter(r => (r.status || '').toUpperCase() === 'OPEN').length;
  }

  get closedTotal(): number {
    return this.records.filter(r => (r.status || '').toUpperCase() === 'CLOSED').length;
  }

  /** Client-side text search over the helicopter identity of each record. */
  get filteredRecords(): Form13Record[] {
    const q = (this.query || '').trim().toLowerCase();
    if (!q) { return this.records; }
    return this.records.filter(r =>
      String(r.id).indexOf(q) !== -1
      || (r.assetCode || '').toLowerCase().indexOf(q) !== -1
      || (r.assetType || '').toLowerCase().indexOf(q) !== -1
      || (r.assetSerial || '').toLowerCase().indexOf(q) !== -1
      || (r.assetRegistration || '').toLowerCase().indexOf(q) !== -1);
  }

  get pagedRecords(): Form13Record[] {
    return this.filteredRecords.slice((this.page - 1) * this.pageSize, this.page * this.pageSize);
  }

  onPageChange(p: number): void { this.page = p; }

  onPageSizeChange(size: number): void { this.pageSize = size; this.page = 1; }

  statusClass(status: string): string {
    return (status || '').toUpperCase() === 'OPEN' ? 'badge-warning' : 'badge-success';
  }

  /** Carried-forward defects, counted from the record's defect list. */
  carriedForwardCount(r: Form13Record): number {
    return (r.defects || []).filter(d => (d.status || '').toUpperCase() === 'CARRIED_FORWARD').length;
  }

  /** Whether a Form -13 still has defects with no disposition — it cannot close yet. */
  hasUndispositioned(r: Form13Record): boolean {
    return (r.openCount || 0) > 0;
  }

  /** Titles of the still-undispositioned defects of a Form -13 (close hint). */
  undispositionedTitles(r: Form13Record): string {
    return (r.defects || []).filter(d => {
      const s = (d.status || '').toUpperCase();
      return s === 'OPEN' || s === 'IN_PROGRESS' || s === 'DEFERRED';
    }).map(d => d.title).join(', ');
  }

  /** New defects go only to the NEWEST open Form 13 of an aircraft. */
  isNewestOpen(r: Form13Record): boolean {
    if ((r.status || '').toUpperCase() !== 'OPEN') { return false; }
    return !this.records.some(o =>
      o.assetId === r.assetId && (o.status || '').toUpperCase() === 'OPEN' && o.id > r.id);
  }

  helicopter(r: Form13Record): string {
    return r.assetCode + ' — ' + r.assetType + ' — ' + r.assetSerial
      + (r.assetRegistration ? ' (' + r.assetRegistration + ')' : '');
  }

  /** Open the aircraft's detail page on the Form 13-2408 section. */
  view(r: Form13Record): void {
    this.router.navigate(['/unit-items', r.assetId], { queryParams: { section: 'defects-open' } });
  }

  /** Open the aircraft's detail page with the "+ Add Defects" modal for this record. */
  addDefects(r: Form13Record): void {
    this.router.navigate(['/unit-items', r.assetId],
      { queryParams: { section: 'defects-open', form13: r.id, addDefects: '1' } });
  }

  /** Close a Form -13 from the grid — allowed only when every defect on it is dispositioned. */
  closeForm13(r: Form13Record): void {
    if (this.hasUndispositioned(r)) { return; }
    if (!confirm('Close Form 13 #' + r.id + '? All its defects are dispositioned.')) { return; }
    this.error = '';
    this.closeMessage = '';
    this.defectService.closeForm13(r.id).subscribe(
      () => {
        this.closeMessage = 'Form 13 #' + r.id + ' closed.';
        this.load();
      },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to close Form 13.'; }
    );
  }
}
