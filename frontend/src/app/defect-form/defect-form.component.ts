import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';

import { ApiService, DefectRequest, UnitItem, WorkOrder } from '../api.service';

@Component({
  selector: 'app-defect-form',
  templateUrl: './defect-form.component.html',
  styleUrls: ['./defect-form.component.css']
})
export class DefectFormComponent implements OnInit {
  assets: UnitItem[] = [];
  workOrders: WorkOrder[] = [];
  loading = false;
  error = '';

  form: DefectRequest = this.emptyForm();

  /** Status symbols (DA Pam 95-4): once entered a symbol is never erased;
   *  it can only be raised in severity, never lowered. */
  symbols = [
    { value: 'X', label: 'X — زمین‌گیر / پرواز ممنوع' },
    { value: 'CIRCLED_X', label: 'Circled X — پرواز با محدودیت' },
    { value: 'DASH', label: 'Dash — وضعیت نامشخص / بازرسی لازم' },
    { value: 'DIAGONAL', label: 'Diagonal — عیب شناخته‌شده غیراضطراری' }
  ];

  constructor(private api: ApiService, private router: Router) { }

  ngOnInit(): void {
    this.loading = true;
    this.api.getUnitItems().subscribe(
      list => { this.assets = list; this.loading = false; },
      () => { this.error = 'Failed to load assets.'; this.loading = false; }
    );
    this.api.getWorkOrders().subscribe(list => this.workOrders = list);
  }

  emptyForm(): DefectRequest {
    return {
      assetId: null, title: '', description: '', ataChapter: '', statusSymbol: 'DIAGONAL',
      status: 'OPEN', reportedBy: '', flightHoursAtReport: null, flightCyclesAtReport: null,
      reportedDate: '', workOrderId: null
    };
  }

  save(): void {
    this.error = '';
    const payload: DefectRequest = { ...this.form, workOrderId: this.form.workOrderId || null, reportedDate: this.form.reportedDate || null };
    this.api.createDefect(payload).subscribe(
      () => this.router.navigate(['/defects']),
      err => { this.error = (err && err.error && err.error.message) || 'Failed to register defect.'; }
    );
  }
}
