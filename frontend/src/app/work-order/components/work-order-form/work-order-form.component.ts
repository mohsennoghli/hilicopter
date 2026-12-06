import { Component, OnInit } from '@angular/core';
import { Router, ActivatedRoute } from '@angular/router';

import { UnitItem } from '../../../unit-item/model/unit-item.model';
import { WorkOrderRequest } from '../../model/work-order.model';
import { UnitItemService } from '../../../unit-item/service/unit-item.service';
import { WorkOrderService } from '../../service/work-order.service';

@Component({
  selector: 'app-work-order-form',
  templateUrl: './work-order-form.component.html',
  styleUrls: ['./work-order-form.component.css']
})
export class WorkOrderFormComponent implements OnInit {
  assets: UnitItem[] = [];
  loading = false;
  error = '';

  form: WorkOrderRequest = this.emptyForm();

  /** Asset id passed from an aircraft's Log Book (?assetId=): the form
   *  preselects that aircraft, and after saving it returns to its
   *  detail page instead of the global work-orders list. */
  returnAssetId: number | null = null;

  types = [
    { value: 'SCHEDULED', label: 'Scheduled' },
    { value: 'UNSCHEDULED', label: 'Unscheduled' },
    { value: 'COMPONENT', label: 'Component' },
    { value: 'SHOP', label: 'Shop' }
  ];

  priorities = [
    { value: 'ROUTINE', label: 'Routine' },
    { value: 'URGENT', label: 'Urgent' },
    { value: 'AOG', label: 'AOG — Aircraft on Ground' }
  ];

  sources = [
    { value: 'PILOT_DEFECT', label: 'Pilot Defect' },
    { value: 'SCHEDULED_PROGRAM', label: 'Scheduled Program' },
    { value: 'INSPECTION', label: 'Inspection' },
    { value: 'COMPONENT_REMOVAL', label: 'Component Removal' },
    { value: 'OTHER', label: 'Other' }
  ];

  constructor(private router: Router, private route: ActivatedRoute, private unitItemService: UnitItemService, private workOrderService: WorkOrderService) { }

  ngOnInit(): void {
    const assetIdParam = this.route.snapshot.queryParamMap.get('assetId');
    const assetId = assetIdParam ? Number(assetIdParam) : NaN;
    if (Number.isFinite(assetId)) {
      this.form.assetId = assetId;
      this.returnAssetId = assetId;
    }
    this.loading = true;
    this.unitItemService.getUnitItems().subscribe(
      list => { this.assets = list; this.loading = false; },
      () => { this.error = 'Failed to load assets.'; this.loading = false; }
    );
  }

  emptyForm(): WorkOrderRequest {
    return {
      woNumber: '', assetId: null, type: 'UNSCHEDULED', priority: 'ROUTINE', source: 'OTHER',
      station: '', plannedStart: '', plannedFinish: '', estHours: null
    };
  }

  /** Where Back (and a successful save) returns to: the aircraft's detail
   *  page when this form was opened from it, otherwise the work orders list. */
  private returnTarget(): any[] {
    return this.returnAssetId != null ? ['/unit-items', this.returnAssetId] : ['/work-orders'];
  }

  /** Leave without saving. */
  goBack(): void {
    this.router.navigate(this.returnTarget());
  }

  save(): void {
    this.error = '';
    const payload: WorkOrderRequest = {
      ...this.form,
      station: this.form.station || null,
      plannedStart: this.form.plannedStart || null,
      plannedFinish: this.form.plannedFinish || null
    };
    this.workOrderService.createWorkOrder(payload).subscribe(
      () => {
        this.router.navigate(this.returnTarget());
      },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to create work order.'; }
    );
  }
}
