import { Component, OnInit } from '@angular/core';

import { AdSbRecord, ApiService, UnitItem } from '../api.service';

@Component({
  selector: 'app-directive-list',
  templateUrl: './directive-list.component.html',
  styleUrls: ['./directive-list.component.css']
})
export class DirectiveListComponent implements OnInit {
  directives: AdSbRecord[] = [];
  assets: UnitItem[] = [];
  loading = false;
  error = '';
  saved = '';

  editingId: number | null = null;
  form: Partial<AdSbRecord> = this.emptyForm();

  types = [
    { value: 'AD', label: 'AD — Airworthiness Directive' },
    { value: 'SB', label: 'SB — Service Bulletin' },
    { value: 'SOF', label: 'SOF — Safety of Flight (پیام ایمنی پرواز)' },
    { value: 'ASAM', label: 'ASAM — Aviation Safety Action Message' },
    { value: 'MWO', label: 'MWO — Modification Work Order' }
  ];
  statuses = ['APPLICABLE', 'NOT_APPLICABLE', 'COMPLIED', 'OVERDUE', 'PENDING'];

  constructor(private api: ApiService) { }

  ngOnInit(): void {
    this.load();
    this.api.getUnitItems().subscribe(list => this.assets = list);
  }

  load(): void {
    this.loading = true;
    this.api.getDirectives().subscribe(
      list => { this.directives = list; this.loading = false; },
      () => { this.error = 'Failed to load directives.'; this.loading = false; }
    );
  }

  emptyForm(): Partial<AdSbRecord> {
    return { assetId: null, referenceNumber: '', title: '', type: 'AD', applicability: '', dueDate: '', status: 'PENDING' };
  }

  startCreate(): void {
    this.editingId = null;
    this.form = this.emptyForm();
    this.saved = '';
  }

  startEdit(d: AdSbRecord): void {
    this.editingId = d.id;
    this.form = { ...d };
    this.saved = '';
  }

  cancel(): void {
    this.editingId = null;
    this.form = this.emptyForm();
  }

  save(): void {
    this.error = '';
    this.saved = '';
    const payload = { ...this.form, assetId: this.form.assetId || null };
    const req = this.editingId != null ? this.api.updateDirective(this.editingId, payload)
      : this.api.createDirective(payload);
    req.subscribe(
      () => { this.saved = 'Directive saved.'; this.cancel(); this.load(); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to save directive.'; }
    );
  }

  statusClass(status: string): string {
    switch ((status || '').toUpperCase()) {
      case 'OVERDUE': return 'badge-danger';
      case 'APPLICABLE': case 'PENDING': return 'badge-warning';
      case 'COMPLIED': return 'badge-success';
      default: return '';
    }
  }
}
