import { Component, OnInit } from '@angular/core';

import { ApiService, Defect, TestRecord, WorkOrder } from '../api.service';

@Component({
  selector: 'app-test-record-list',
  templateUrl: './test-record-list.component.html',
  styleUrls: ['./test-record-list.component.css']
})
export class TestRecordListComponent implements OnInit {
  records: TestRecord[] = [];
  workOrders: WorkOrder[] = [];
  defects: Defect[] = [];
  loading = false;
  error = '';
  saved = '';

  form: Partial<TestRecord> = this.emptyForm();

  testTypes = [
    { value: 'GROUND_RUN', label: 'Ground Run — گراند ران' },
    { value: 'OPERATIONAL_CHECK', label: 'Operational Check — چک عملیاتی' },
    { value: 'MAINTENANCE_TEST_FLIGHT', label: 'Maintenance Test Flight — پرواز آزمایشی تعمیراتی' },
    { value: 'TI_INSPECTION', label: 'TI Inspection — بازرسی مستقل TI' }
  ];

  constructor(private api: ApiService) { }

  ngOnInit(): void {
    this.load();
    this.api.getWorkOrders().subscribe(list => this.workOrders = list);
    this.api.getDefects().subscribe(list => this.defects = list);
  }

  load(): void {
    this.loading = true;
    this.api.getTestRecords().subscribe(
      list => { this.records = list; this.loading = false; },
      () => { this.error = 'Failed to load test records.'; this.loading = false; }
    );
  }

  emptyForm(): Partial<TestRecord> {
    return { workOrderId: null, defectId: null, testType: 'GROUND_RUN', performedBy: '', testedBy: '', inspector: '', result: 'PASS', remarks: '', testDate: '' };
  }

  save(): void {
    this.error = '';
    this.saved = '';
    const payload = { ...this.form, defectId: this.form.defectId || null, testDate: this.form.testDate || null };
    this.api.createTestRecord(payload).subscribe(
      () => { this.saved = 'Test record saved.'; this.form = this.emptyForm(); this.load(); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to save test record.'; }
    );
  }

  resultClass(result: string): string {
    return (result || '').toUpperCase() === 'PASS' ? 'badge-success' : 'badge-danger';
  }
}
