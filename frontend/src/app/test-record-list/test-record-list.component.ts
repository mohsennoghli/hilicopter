import { Component, OnInit } from '@angular/core';

import { ApiService, Defect, TestRecord, WorkOrder } from '../api.service';

@Component({
  selector: 'app-test-record-list',
  templateUrl: './test-record-list.component.html',
  styleUrls: ['./test-record-list.component.css']
})
export class TestRecordListComponent implements OnInit {
  records: TestRecord[] = [];
  /** Pagination over the test records grid (page size 20 by default). */
  page = 1;
  pageSize = 20;
  workOrders: WorkOrder[] = [];
  defects: Defect[] = [];
  loading = false;
  error = '';
  saved = '';

  form: Partial<TestRecord> = this.emptyForm();
  /** True while the new-record form is open as a modal dialog. */
  modalOpen = false;

  testTypes = [
    { value: 'GROUND_RUN', label: 'Ground Run' },
    { value: 'OPERATIONAL_CHECK', label: 'Operational Check' },
    { value: 'MAINTENANCE_TEST_FLIGHT', label: 'Maintenance Test Flight' },
    { value: 'TI_INSPECTION', label: 'TI Inspection' }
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
      list => { this.records = list; this.page = 1; this.loading = false; },
      () => { this.error = 'Failed to load test records.'; this.loading = false; }
    );
  }

  /** Current page of the test records grid. */
  get pagedRecords(): TestRecord[] {
    return this.records.slice((this.page - 1) * this.pageSize, this.page * this.pageSize);
  }

  onPageChange(p: number): void { this.page = p; }

  onPageSizeChange(size: number): void { this.pageSize = size; this.page = 1; }

  startCreate(): void {
    this.form = this.emptyForm();
    this.saved = '';
    this.modalOpen = true;
  }

  cancel(): void {
    this.form = this.emptyForm();
    this.modalOpen = false;
  }

  emptyForm(): Partial<TestRecord> {
    return { workOrderId: null, defectId: null, testType: 'GROUND_RUN', performedBy: '', testedBy: '', inspector: '', result: 'PASS', remarks: '', testDate: '' };
  }

  save(): void {
    this.error = '';
    this.saved = '';
    const payload = { ...this.form, defectId: this.form.defectId || null, testDate: this.form.testDate || null };
    this.api.createTestRecord(payload).subscribe(
      () => { this.saved = 'Test record saved.'; this.form = this.emptyForm(); this.modalOpen = false; this.load(); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to save test record.'; }
    );
  }

  resultClass(result: string): string {
    return (result || '').toUpperCase() === 'PASS' ? 'badge-success' : 'badge-danger';
  }
}
