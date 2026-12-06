import { Component } from '@angular/core';
import { Router } from '@angular/router';

import { UnitItem } from '../../../unit-item/model/unit-item.model';
import { UnitItemService } from '../../../unit-item/service/unit-item.service';

/**
 * Entry to form 12-2408 from the main menu (CH-19/CH-20): search by tail
 * number or serial number, then open the aircraft's detail page with the
 * Aviator and Flight Record (Form 12-2408) section open.
 */
@Component({
  selector: 'app-flight-record-search',
  templateUrl: './flight-record-search.component.html',
  styleUrls: ['./flight-record-search.component.css']
})
export class FlightRecordSearchComponent {
  query = '';
  results: UnitItem[] = [];
  searched = false;
  loading = false;
  error = '';

  constructor(private router: Router, private unitItemService: UnitItemService) { }

  search(): void {
    const q = (this.query || '').trim();
    if (!q) { return; }
    this.loading = true;
    this.error = '';
    this.unitItemService.searchUnitItems(q).subscribe(
      list => { this.results = list; this.searched = true; this.loading = false; },
      () => { this.error = 'Search failed.'; this.loading = false; }
    );
  }

  openFlightRecords(asset: UnitItem): void {
    this.router.navigate(['/unit-items', asset.id], { queryParams: { section: 'flight-records' } });
  }
}
