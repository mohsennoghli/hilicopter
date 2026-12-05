import { Component, OnInit } from '@angular/core';

import { ApiService, WorkOrder } from '../api.service';

@Component({
  selector: 'app-work-order-list',
  templateUrl: './work-order-list.component.html',
  styleUrls: ['./work-order-list.component.css']
})
export class WorkOrderListComponent implements OnInit {
  workOrders: WorkOrder[] = [];
  loading = false;
  error = '';

  constructor(private api: ApiService) { }

  ngOnInit(): void {
    this.loading = true;
    this.api.getWorkOrders().subscribe(
      list => { this.workOrders = list; this.loading = false; },
      () => { this.error = 'Failed to load work orders.'; this.loading = false; }
    );
  }

  statusClass(status: string): string {
    switch ((status || '').toUpperCase()) {
      case 'OPEN': return 'badge-info';
      case 'IN PROGRESS': return 'badge-warning';
      case 'COMPLETED': case 'CLOSED': return 'badge-success';
      case 'CANCELLED': return 'badge-danger';
      default: return '';
    }
  }

  priorityClass(priority: string): string {
    switch ((priority || '').toUpperCase()) {
      case 'HIGH': case 'URGENT': return 'badge-danger';
      case 'MEDIUM': return 'badge-warning';
      case 'LOW': return 'badge-success';
      default: return '';
    }
  }
}
