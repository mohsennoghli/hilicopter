import { Component, OnInit } from '@angular/core';

import { ExplodedViewFigure } from '../../model/program.model';
import { ProgramService } from '../../service/program.service';

@Component({
  selector: 'app-exploded-view-figure-list',
  templateUrl: './exploded-view-figure-list.component.html',
  styleUrls: ['./exploded-view-figure-list.component.css']
})
export class ExplodedViewFigureListComponent implements OnInit {
  figures: ExplodedViewFigure[] = [];
  /** Client-side text search over figure number, title and group. */
  query = '';
  /** Pagination over the figures grid (page size 20 by default). */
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
    this.programService.getExplodedViewFigures().subscribe(
      list => { this.figures = list; this.page = 1; this.loading = false; },
      () => { this.error = 'Failed to load exploded-view figures.'; this.loading = false; }
    );
  }

  get filteredFigures(): ExplodedViewFigure[] {
    const q = (this.query || '').trim().toLowerCase();
    if (!q) { return this.figures; }
    return this.figures.filter(f =>
      (f.figureNo || '').toLowerCase().indexOf(q) !== -1
      || (f.title || '').toLowerCase().indexOf(q) !== -1
      || (f.functionalGroup || '').toLowerCase().indexOf(q) !== -1
      || (f.manualPage || '').toLowerCase().indexOf(q) !== -1);
  }

  get pagedFigures(): ExplodedViewFigure[] {
    return this.filteredFigures.slice((this.page - 1) * this.pageSize, this.page * this.pageSize);
  }

  onPageChange(p: number): void { this.page = p; }

  onPageSizeChange(size: number): void { this.pageSize = size; this.page = 1; }

  applyFilter(): void { this.page = 1; }

  clearFilter(): void { this.query = ''; this.page = 1; }
}
