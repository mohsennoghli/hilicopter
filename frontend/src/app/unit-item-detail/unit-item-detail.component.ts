import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';

import { ApiService, Assembly, HistoryRecord, LogbookEntry, MaintenanceProgram, UnitItemDetail } from '../api.service';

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
  loading = false;
  error = '';
  activeTab: 'logbook' | 'history' = 'logbook';

  constructor(private route: ActivatedRoute, private api: ApiService) { }

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.loading = true;
    this.api.getUnitItem(id).subscribe(
      item => { this.item = item; this.loading = false; },
      () => { this.error = 'Failed to load helicopter.'; this.loading = false; }
    );
    this.api.getLogbook(id).subscribe(entries => this.logbook = entries);
    this.api.getHistory(id).subscribe(records => this.history = records);
    this.api.getPrograms(id).subscribe(list => this.programs = list);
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
    switch ((status || '').toUpperCase()) {
      case 'DUE': case 'OVERDUE': return 'badge-danger';
      case 'DUE SOON': return 'badge-warning';
      case 'OK': return 'badge-success';
      default: return '';
    }
  }
}
