import { Component, EventEmitter, Input, OnChanges, Output, SimpleChanges } from '@angular/core';

/**
 * Shared client-side pagination for the list grids. The parent owns the
 * full (already filtered) array and the current page/page size; this
 * component only renders the controls and reports the user's choice.
 * Page buttons use an ellipsis window: 1 … c-2 c-1 c c+1 c+2 … N.
 */
@Component({
  selector: 'app-pagination',
  templateUrl: './pagination.component.html',
  styleUrls: ['./pagination.component.css']
})
export class PaginationComponent implements OnChanges {
  @Input() totalItems = 0;
  @Input() pageSize = 20;
  @Input() currentPage = 1;
  @Output() pageChange = new EventEmitter<number>();
  @Output() pageSizeChange = new EventEmitter<number>();

  pageSizes = [10, 20, 50];
  pages: (number | string)[] = [];

  ngOnChanges(_changes: SimpleChanges): void {
    this.pages = this.buildPages();
  }

  get totalPages(): number {
    return Math.max(1, Math.ceil(this.totalItems / this.pageSize));
  }

  get firstItem(): number {
    return this.totalItems === 0 ? 0 : (this.currentPage - 1) * this.pageSize + 1;
  }

  get lastItem(): number {
    return Math.min(this.totalItems, this.currentPage * this.pageSize);
  }

  goTo(page: number | string): void {
    if (typeof page !== 'number') { return; }
    if (page >= 1 && page <= this.totalPages && page !== this.currentPage) {
      this.pageChange.emit(page);
    }
  }

  onPageSizeChange(size: number): void {
    this.pageSizeChange.emit(size);
  }

  private buildPages(): (number | string)[] {
    const total = this.totalPages;
    const cur = this.currentPage;
    const out: (number | string)[] = [];
    const push = (p: number | string) => { if (out[out.length - 1] !== p) { out.push(p); } };
    for (let p = 1; p <= total; p++) {
      if (p === 1 || p === total || Math.abs(p - cur) <= 2) { push(p); }
      else if (p === cur - 3 || p === cur + 3) { push('…'); }
    }
    return out;
  }
}
