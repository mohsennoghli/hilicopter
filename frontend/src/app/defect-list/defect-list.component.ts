import { Component, OnInit } from '@angular/core';

import { ApiService, Defect, RecurringDefect } from '../api.service';

@Component({
  selector: 'app-defect-list',
  templateUrl: './defect-list.component.html',
  styleUrls: ['./defect-list.component.css']
})
export class DefectListComponent implements OnInit {
  defects: Defect[] = [];
  recurring: RecurringDefect[] = [];
  loading = false;
  error = '';

  constructor(private api: ApiService) { }

  ngOnInit(): void {
    this.loading = true;
    this.api.getDefects().subscribe(
      list => { this.defects = list; this.loading = false; },
      () => { this.error = 'Failed to load defects.'; this.loading = false; }
    );
    this.api.getRecurringDefects().subscribe(list => this.recurring = list);
  }

  statusClass(status: string): string {
    switch ((status || '').toUpperCase()) {
      case 'OPEN': return 'badge-danger';
      case 'IN PROGRESS': return 'badge-warning';
      case 'CLOSED': case 'RESOLVED': return 'badge-success';
      case 'CARRIED FORWARD': return 'badge-info';
      default: return '';
    }
  }
}
