import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';

import { WorkOrderDetail } from '../../model/work-order.model';
import { WorkOrderService } from '../../service/work-order.service';

@Component({
  selector: 'app-work-order-detail',
  templateUrl: './work-order-detail.component.html',
  styleUrls: ['./work-order-detail.component.css']
})
export class WorkOrderDetailComponent implements OnInit {
  detail: WorkOrderDetail | null = null;
  loading = false;
  error = '';
  notice = '';
  shopName = '';

  constructor(private route: ActivatedRoute, private workOrderService: WorkOrderService) { }

  ngOnInit(): void {
    this.load();
  }

  load(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.loading = true;
    this.workOrderService.getWorkOrderDetail(id).subscribe(
      d => { this.detail = d; this.shopName = d.workOrder.shop || ''; this.loading = false; },
      () => { this.error = 'Failed to load work order.'; this.loading = false; }
    );
  }

  get w() { return this.detail ? this.detail.workOrder : null; }

  sendToShop(): void {
    this.error = ''; this.notice = '';
    this.workOrderService.sendWorkOrderToShop(this.w.id, this.shopName).subscribe(
      () => { this.notice = 'Work order sent to shop "' + this.shopName + '" (OPEN).'; this.load(); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to send to shop.'; }
    );
  }
}
