import { Component, OnInit, OnDestroy } from '@angular/core';
import { Router, NavigationEnd } from '@angular/router';
import { Subject } from 'rxjs';
import { filter, takeUntil } from 'rxjs/operators';

import { ApiService, UnitItem } from './api.service';

/**
 * CAMP AHM-style app shell: black top bar, no left sidebar. The centre of the
 * bar holds the "Aircraft Health Management" title and the four module pills
 * (Maintenance Tracking / Inventory / Flight Scheduling / Analytics), each
 * mapped to the closest existing route (see README "Look & Feel"). The light
 * strip below names the current view and holds every section link.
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
  activeModule: 'tracking' | 'inventory' | 'scheduling' | 'analytics' = 'tracking';
  viewName = 'Fleet Dashboard';
  private destroy$ = new Subject<void>();

  constructor(private api: ApiService, private router: Router) { }

  ngOnInit(): void {
    this.api.getUnitItems().subscribe(
      items => { this.assets = items; },
      () => { this.assets = []; }
    );
    this.syncWithUrl(this.router.url);
    this.router.events.pipe(
      filter(e => e instanceof NavigationEnd),
      takeUntil(this.destroy$)
    ).subscribe((e: NavigationEnd) => this.syncWithUrl(e.urlAfterRedirects));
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

  private syncWithUrl(url: string): void {
    const m = url.match(/^\/unit-items\/(\d+)/);
    this.selectedAssetId = m ? Number(m[1]) : null;

    if (url.startsWith('/life-extensions')) {
      this.activeModule = 'inventory';
      this.viewName = 'Inventory — Life Extensions';
    } else if (url.startsWith('/activity-cards')) {
      this.activeModule = 'scheduling';
      this.viewName = 'Flight Scheduling — Activity Cards';
    } else if (url.startsWith('/work-orders')) {
      this.activeModule = 'analytics';
      this.viewName = m ? 'Work Order Detail' : 'Analytics — Work Orders';
    } else {
      this.activeModule = 'tracking';
      if (m) {
        this.viewName = 'Aircraft Dashboard';
      } else if (url.startsWith('/defects')) {
        this.viewName = 'Fleet Discrepancies';
      } else if (url.startsWith('/directives')) {
        this.viewName = 'AD/SB Manager — Directives';
      } else if (url.startsWith('/test-records')) {
        this.viewName = 'Test Records';
      } else if (url.indexOf('/print') !== -1) {
        this.viewName = 'Print Forms';
      } else {
        this.viewName = 'Fleet Dashboard';
      }
    }
  }
}
