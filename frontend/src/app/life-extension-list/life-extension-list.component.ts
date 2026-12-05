import { Component, OnInit } from '@angular/core';

import { ApiService, LifeExtension, PartItem } from '../api.service';

@Component({
  selector: 'app-life-extension-list',
  templateUrl: './life-extension-list.component.html',
  styleUrls: ['./life-extension-list.component.css']
})
export class LifeExtensionListComponent implements OnInit {
  extensions: LifeExtension[] = [];
  parts: PartItem[] = [];
  loading = false;
  error = '';
  saved = '';

  selectedPart: PartItem | null = null;
  form: Partial<LifeExtension> = this.emptyForm();

  bases = [
    { value: 'INSPECTION', label: 'Inspection — بازرسی' },
    { value: 'OVERHAUL', label: 'Overhaul — اورهال' },
    { value: 'ENGINEERING_ORDER', label: 'Engineering Order — دستور مهندسی' },
    { value: 'MANUFACTURER_SB', label: 'Manufacturer SB — بولتن سازنده' }
  ];

  constructor(private api: ApiService) { }

  ngOnInit(): void {
    this.load();
    this.api.getLifeLimitedParts().subscribe(list => this.parts = list);
  }

  load(): void {
    this.loading = true;
    this.api.getLifeExtensions().subscribe(
      list => { this.extensions = list; this.loading = false; },
      () => { this.error = 'Failed to load life extensions.'; this.loading = false; }
    );
  }

  emptyForm(): Partial<LifeExtension> {
    return {
      partId: null, newLimitHours: null, newLimitCycles: null, newLimitDate: '',
      reason: '', basis: 'ENGINEERING_ORDER', authority: '', authorityReference: '',
      approvedBy: '', approvedDate: '', effectiveDate: '', status: 'REQUESTED'
    };
  }

  onPartChange(): void {
    this.selectedPart = this.parts.find(p => p.id === this.form.partId) || null;
  }

  save(): void {
    this.error = '';
    this.saved = '';
    const payload = { ...this.form, newLimitDate: this.form.newLimitDate || null, approvedDate: this.form.approvedDate || null, effectiveDate: this.form.effectiveDate || null };
    this.api.createLifeExtension(payload).subscribe(
      () => { this.saved = 'Life extension saved.'; this.form = this.emptyForm(); this.selectedPart = null; this.load(); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to save life extension.'; }
    );
  }

  approve(e: LifeExtension): void {
    this.error = '';
    this.api.updateLifeExtensionStatus(e.id, 'APPROVED').subscribe(
      () => { this.saved = 'Life extension approved; part limits updated.'; this.load(); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to approve life extension.'; }
    );
  }

  reject(e: LifeExtension): void {
    this.error = '';
    this.api.updateLifeExtensionStatus(e.id, 'REJECTED').subscribe(
      () => { this.saved = 'Life extension rejected.'; this.load(); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to reject life extension.'; }
    );
  }

  statusClass(status: string): string {
    switch ((status || '').toUpperCase()) {
      case 'APPROVED': return 'badge-success';
      case 'REJECTED': return 'badge-danger';
      case 'REQUESTED': return 'badge-warning';
      default: return '';
    }
  }
}
