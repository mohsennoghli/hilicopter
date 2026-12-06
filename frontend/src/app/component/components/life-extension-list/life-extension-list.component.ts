import { Component, OnInit } from '@angular/core';

import { LifeExtension, PartItem } from '../../model/component.model';
import { ComponentService } from '../../service/component.service';

@Component({
  selector: 'app-life-extension-list',
  templateUrl: './life-extension-list.component.html',
  styleUrls: ['./life-extension-list.component.css']
})
export class LifeExtensionListComponent implements OnInit {
  extensions: LifeExtension[] = [];
  /** Pagination over the life extensions grid (page size 20 by default). */
  page = 1;
  pageSize = 20;
  parts: PartItem[] = [];
  loading = false;
  error = '';
  saved = '';

  selectedPart: PartItem | null = null;
  /** True while the new-request form is open as a modal dialog. */
  modalOpen = false;
  form: Partial<LifeExtension> = this.emptyForm();

  bases = [
    { value: 'INSPECTION', label: 'Inspection' },
    { value: 'OVERHAUL', label: 'Overhaul' },
    { value: 'ENGINEERING_ORDER', label: 'Engineering Order' },
    { value: 'MANUFACTURER_SB', label: 'Manufacturer SB' }
  ];

  constructor(private componentService: ComponentService) { }

  ngOnInit(): void {
    this.load();
    this.componentService.getLifeLimitedParts().subscribe(list => this.parts = list);
  }

  load(): void {
    this.loading = true;
    this.componentService.getLifeExtensions().subscribe(
      list => { this.extensions = list; this.page = 1; this.loading = false; },
      () => { this.error = 'Failed to load life extensions.'; this.loading = false; }
    );
  }

  /** Current page of the life extensions grid. */
  get pagedExtensions(): LifeExtension[] {
    return this.extensions.slice((this.page - 1) * this.pageSize, this.page * this.pageSize);
  }

  onPageChange(p: number): void { this.page = p; }

  onPageSizeChange(size: number): void { this.pageSize = size; this.page = 1; }

  emptyForm(): Partial<LifeExtension> {
    return {
      partId: null, newLimitHours: null, newLimitCycles: null, newLimitDate: '',
      reason: '', basis: 'ENGINEERING_ORDER', authority: '', authorityReference: '',
      approvedBy: '', approvedDate: '', effectiveDate: '', status: 'REQUESTED'
    };
  }

  startCreate(): void {
    this.form = this.emptyForm();
    this.selectedPart = null;
    this.saved = '';
    this.modalOpen = true;
  }

  cancel(): void {
    this.form = this.emptyForm();
    this.selectedPart = null;
    this.modalOpen = false;
  }

  onPartChange(): void {
    this.selectedPart = this.parts.find(p => p.id === this.form.partId) || null;
  }

  save(): void {
    this.error = '';
    this.saved = '';
    const payload = { ...this.form, newLimitDate: this.form.newLimitDate || null, approvedDate: this.form.approvedDate || null, effectiveDate: this.form.effectiveDate || null };
    this.componentService.createLifeExtension(payload).subscribe(
      () => { this.saved = 'Life extension saved.'; this.form = this.emptyForm(); this.selectedPart = null; this.modalOpen = false; this.load(); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to save life extension.'; }
    );
  }

  approve(e: LifeExtension): void {
    this.error = '';
    this.componentService.updateLifeExtensionStatus(e.id, 'APPROVED').subscribe(
      () => { this.saved = 'Life extension approved; part limits updated.'; this.load(); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to approve life extension.'; }
    );
  }

  reject(e: LifeExtension): void {
    this.error = '';
    this.componentService.updateLifeExtensionStatus(e.id, 'REJECTED').subscribe(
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
