import { Component, OnInit } from '@angular/core';

import { WorkOrder } from '../../model/work-order.model';
import { WorkOrderService } from '../../service/work-order.service';

@Component({
  selector: 'app-work-order-list',
  templateUrl: './work-order-list.component.html',
  styleUrls: ['./work-order-list.component.css']
})
export class WorkOrderListComponent implements OnInit {
  workOrders: WorkOrder[] = [];
  /** Pagination over the work orders grid (page size 20 by default). */
  page = 1;
  pageSize = 20;
  loading = false;
  error = '';

  constructor(private workOrderService: WorkOrderService) { }

  ngOnInit(): void {
    this.loading = true;
    this.workOrderService.getWorkOrders().subscribe(
      list => { this.workOrders = list; this.page = 1; this.loading = false; },
      () => { this.error = 'Failed to load work orders.'; this.loading = false; }
    );
  }

  /** Current page of the work orders grid. */
  get pagedWorkOrders(): WorkOrder[] {
    return this.workOrders.slice((this.page - 1) * this.pageSize, this.page * this.pageSize);
  }

  onPageChange(p: number): void { this.page = p; }

  onPageSizeChange(size: number): void { this.pageSize = size; this.page = 1; }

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
