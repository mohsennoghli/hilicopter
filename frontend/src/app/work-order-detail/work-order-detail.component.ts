import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';

import { ApiService, WorkOrderDetail } from '../api.service';

@Component({
  selector: 'app-work-order-detail',
  templateUrl: './work-order-detail.component.html',
  styleUrls: ['./work-order-detail.component.css']
})
export class WorkOrderDetailComponent implements OnInit {
  detail: WorkOrderDetail | null = null;
  loading = false;
  error = '';

  constructor(private api: ApiService, private route: ActivatedRoute) { }

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.loading = true;
    this.api.getWorkOrderDetail(id).subscribe(
      d => { this.detail = d; this.loading = false; },
      () => { this.error = 'Failed to load work order.'; this.loading = false; }
    );
  }

  get w() { return this.detail ? this.detail.workOrder : null; }
}
