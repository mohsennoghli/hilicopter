import { Component, OnInit } from '@angular/core';

import { StandardFailure } from '../../model/program.model';
import { ProgramService } from '../../service/program.service';

@Component({
  selector: 'app-standard-failure-list',
  templateUrl: './standard-failure-list.component.html',
  styleUrls: ['./standard-failure-list.component.css']
})
export class StandardFailureListComponent implements OnInit {
  failures: StandardFailure[] = [];
  /** Client-side text search over code, title, system and source. */
  query = '';
  /** Pagination over the failures grid (page size 20 by default). */
  page = 1;
  pageSize = 20;
  loading = false;
  error = '';

  constructor(private programService: ProgramService) { }

  ngOnInit(): void {
    this.load();
  }

  load(): void {
    this.loading = true;
    this.programService.getStandardFailures().subscribe(
      list => { this.failures = list; this.page = 1; this.loading = false; },
      () => { this.error = 'Failed to load standard failures.'; this.loading = false; }
    );
  }

  get filteredFailures(): StandardFailure[] {
    const q = (this.query || '').trim().toLowerCase();
    if (!q) { return this.failures; }
    return this.failures.filter(f =>
      (f.code || '').toLowerCase().indexOf(q) !== -1
      || (f.title || '').toLowerCase().indexOf(q) !== -1
      || (f.systemArea || '').toLowerCase().indexOf(q) !== -1
      || (f.applicableTypes || '').toLowerCase().indexOf(q) !== -1
      || (f.sourceKind || '').toLowerCase().indexOf(q) !== -1
      || (f.sourceName || '').toLowerCase().indexOf(q) !== -1);
  }

  get pagedFailures(): StandardFailure[] {
    return this.filteredFailures.slice((this.page - 1) * this.pageSize, this.page * this.pageSize);
  }

  onPageChange(p: number): void { this.page = p; }

  onPageSizeChange(size: number): void { this.pageSize = size; this.page = 1; }

  applyFilter(): void { this.page = 1; }

  clearFilter(): void { this.query = ''; this.page = 1; }

  sourceKindClass(kind: string): string {
    switch ((kind || '').toUpperCase()) {
      case 'NO_DATA':
      case 'EXCLUDED_NOTE':
        return 'badge-warning';
      case 'INVESTIGATION':
        return 'badge-success';
      default:
        return '';
    }
  }
}
