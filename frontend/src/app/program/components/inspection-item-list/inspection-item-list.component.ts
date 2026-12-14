import { Component, OnInit } from '@angular/core';

import { InspectionItem, Reference } from '../../model/program.model';
import { ProgramService } from '../../service/program.service';
import { LanguageService } from '../../../shared/i18n/language.service';

@Component({
  selector: 'app-inspection-item-list',
  templateUrl: './inspection-item-list.component.html',
  styleUrls: ['./inspection-item-list.component.css']
})
export class InspectionItemListComponent implements OnInit {
  items: InspectionItem[] = [];
  references: Reference[] = [];
  /** Pagination over the inspection items grid (page size 20 by default). */
  page = 1;
  pageSize = 20;
  loading = false;
  error = '';
  saved = '';

  editingId: number | null = null;
  /** True while the new/edit form is open as a modal dialog. */
  modalOpen = false;
  form: Partial<InspectionItem> = this.emptyForm();

  constructor(private language: LanguageService, private programService: ProgramService) { }

  ngOnInit(): void {
    this.load();
    this.programService.getReferences().subscribe(list => this.references = list);
  }

  load(): void {
    this.loading = true;
    this.programService.getInspectionItems().subscribe(
      list => { this.items = list; this.page = 1; this.loading = false; },
      () => { this.error = 'Failed to load inspection items.'; this.loading = false; }
    );
  }

  /** Current page of the inspection items grid. */
  get pagedItems(): InspectionItem[] {
    return this.items.slice((this.page - 1) * this.pageSize, this.page * this.pageSize);
  }

  onPageChange(p: number): void { this.page = p; }

  onPageSizeChange(size: number): void { this.pageSize = size; this.page = 1; }

  emptyForm(): Partial<InspectionItem> {
    return {
      description: '', referenceCode: null,
      frequencyHours: null, frequencyDays: null,
      frequencyWeek: null, frequencyMonth: null, frequencyYear: null
    };
  }

  startCreate(): void {
    this.editingId = null;
    this.form = this.emptyForm();
    this.saved = '';
    this.modalOpen = true;
  }

  startEdit(item: InspectionItem): void {
    this.editingId = item.id;
    this.form = { ...item };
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
    const payload = { ...this.form, referenceCode: (this.form.referenceCode || '').trim() || null };
    const req = this.editingId != null ? this.programService.updateInspectionItem(this.editingId, payload)
      : this.programService.createInspectionItem(payload);
    req.subscribe(
      () => { this.saved = 'Inspection item saved.'; this.cancel(); this.load(); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to save inspection item.'; }
    );
  }

  /** Delete only after confirmation, and only when the item is unused (CH-37). */
  deleteItem(item: InspectionItem): void {
    if (!this.language.confirm('Delete inspection item "' + item.description + '"?')) { return; }
    this.error = '';
    this.saved = '';
    this.programService.deleteInspectionItem(item.id).subscribe(
      () => { this.saved = 'Inspection item deleted.'; this.load(); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to delete inspection item.'; }
    );
  }

  /** Frequency as a short text: hours/days/weeks/months/years, whichever is set. */
  frequencyText(item: InspectionItem): string {
    const bits: string[] = [];
    if (item.frequencyHours != null) { bits.push(item.frequencyHours + 'h'); }
    if (item.frequencyDays != null) { bits.push(item.frequencyDays + 'd'); }
    if (item.frequencyWeek != null) { bits.push(item.frequencyWeek + 'w'); }
    if (item.frequencyMonth != null) { bits.push(item.frequencyMonth + 'mo'); }
    if (item.frequencyYear != null) { bits.push(item.frequencyYear + 'y'); }
    return bits.length ? bits.join(' / ') : '—';
  }
}
