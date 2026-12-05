import { Component, OnInit, OnDestroy } from '@angular/core';
import { Router } from '@angular/router';
import { Subject } from 'rxjs';
import { debounceTime, distinctUntilChanged, switchMap, takeUntil } from 'rxjs/operators';

import { ApiService, UnitItem } from '../api.service';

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
      items => { this.items = items; this.loading = false; },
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
      items => { this.items = items; this.loading = false; },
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
}
