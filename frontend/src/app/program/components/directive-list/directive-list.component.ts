import { Component, OnInit } from '@angular/core';

import { UnitItem } from '../../../unit-item/model/unit-item.model';
import { AdSbRecord } from '../../model/program.model';
import { UnitItemService } from '../../../unit-item/service/unit-item.service';
import { ProgramService } from '../../service/program.service';

@Component({
  selector: 'app-directive-list',
  templateUrl: './directive-list.component.html',
  styleUrls: ['./directive-list.component.css']
})
export class DirectiveListComponent implements OnInit {
  directives: AdSbRecord[] = [];
  /** Pagination over the directives grid (page size 20 by default). */
  page = 1;
  pageSize = 20;
  assets: UnitItem[] = [];
  loading = false;
  error = '';
  saved = '';

  editingId: number | null = null;
  /** True while the new/edit form is open as a modal dialog. */
  modalOpen = false;
  form: Partial<AdSbRecord> = this.emptyForm();

  types = [
    { value: 'AD', label: 'AD — Airworthiness Directive' },
    { value: 'SB', label: 'SB — Service Bulletin' },
    { value: 'SOF', label: 'SOF — Safety of Flight' },
    { value: 'ASAM', label: 'ASAM — Aviation Safety Action Message' },
    { value: 'MWO', label: 'MWO — Modification Work Order' }
  ];
  statuses = ['APPLICABLE', 'NOT_APPLICABLE', 'COMPLIED', 'OVERDUE', 'PENDING'];

  constructor(private unitItemService: UnitItemService, private programService: ProgramService) { }

  ngOnInit(): void {
    this.load();
    this.unitItemService.getUnitItems().subscribe(list => this.assets = list);
  }

  load(): void {
    this.loading = true;
    this.programService.getDirectives().subscribe(
      list => { this.directives = list; this.page = 1; this.loading = false; },
      () => { this.error = 'Failed to load directives.'; this.loading = false; }
    );
  }

  /** Current page of the directives grid. */
  get pagedDirectives(): AdSbRecord[] {
    return this.directives.slice((this.page - 1) * this.pageSize, this.page * this.pageSize);
  }

  onPageChange(p: number): void { this.page = p; }

  onPageSizeChange(size: number): void { this.pageSize = size; this.page = 1; }

  emptyForm(): Partial<AdSbRecord> {
    return { assetId: null, referenceNumber: '', title: '', type: 'AD', applicability: '', dueDate: '', status: 'PENDING' };
  }

  startCreate(): void {
    this.editingId = null;
    this.form = this.emptyForm();
    this.saved = '';
    this.modalOpen = true;
  }

  startEdit(d: AdSbRecord): void {
    this.editingId = d.id;
    this.form = { ...d };
    this.saved = '';
    this.modalOpen = true;
  }

  cancel(): void {
    this.editingId = null;
    this.form = this.emptyForm();
    this.modalOpen = false;
  }

  save(): void {
    this.error = '';
    this.saved = '';
    const payload = { ...this.form, assetId: this.form.assetId || null };
    const req = this.editingId != null ? this.programService.updateDirective(this.editingId, payload)
      : this.programService.createDirective(payload);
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
