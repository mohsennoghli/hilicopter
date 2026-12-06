import { Component, OnInit, OnDestroy } from '@angular/core';
import { Router, NavigationEnd } from '@angular/router';
import { Subject } from 'rxjs';
import { filter, takeUntil } from 'rxjs/operators';

import { ApiService, UnitItem } from './api.service';

/**
 * App shell: black top bar with the brand and the aircraft selector only.
 * The module pills and the section links were removed: every form now
 * lives under the Unit Item detail page (Log Book / Historical), so the
 * top bar is just the brand plus a quick jump to any aircraft.
 */
@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent implements OnInit, OnDestroy {
  title = 'Helicopter Maintenance';
  assets: UnitItem[] = [];
  selectedAssetId: number | null = null;
  private destroy$ = new Subject<void>();

  constructor(private api: ApiService, private router: Router) { }

  ngOnInit(): void {
    this.api.getUnitItems().subscribe(
      items => { this.assets = items; },
      () => { this.assets = []; }
    );
    this.syncAssetFromUrl(this.router.url);
    this.router.events.pipe(
      filter(e => e instanceof NavigationEnd),
      takeUntil(this.destroy$)
    ).subscribe((e: NavigationEnd) => this.syncAssetFromUrl(e.urlAfterRedirects));
  }

  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
  }

  onAssetSelect(): void {
    if (this.selectedAssetId == null) {
      this.router.navigate(['/']);
    } else {
      this.router.navigate(['/unit-items', this.selectedAssetId]);
    }
  }

  /** Keep the aircraft selector in sync when arriving via another route. */
  private syncAssetFromUrl(url: string): void {
    const m = url.match(/^\/unit-items\/(\d+)/);
    this.selectedAssetId = m ? Number(m[1]) : null;
  }
}
