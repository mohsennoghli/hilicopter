import { Component, OnInit } from '@angular/core';

import { UnitItem } from '../../../unit-item/model/unit-item.model';
import { InspectionItem, InspectionTemplate, Reference } from '../../model/program.model';
import { UnitItemService } from '../../../unit-item/service/unit-item.service';
import { ProgramService } from '../../service/program.service';
import { LanguageService } from '../../../shared/i18n/language.service';
import { ComponentService } from '../../../component/service/component.service';
import { AircraftTypeOption, aircraftTypeLabel, aircraftTypeOptions }
  from '../../../shared/aircraft-type-options';

@Component({
  selector: 'app-inspection-template-list',
  templateUrl: './inspection-template-list.component.html',
  styleUrls: ['./inspection-template-list.component.css']
})
export class InspectionTemplateListComponent implements OnInit {
  templates: InspectionTemplate[] = [];
  items: InspectionItem[] = [];
  references: Reference[] = [];
  assets: UnitItem[] = [];
  /** Pagination over the templates grid (page size 20 by default). */
  page = 1;
  pageSize = 20;
  loading = false;
  error = '';
  saved = '';
  /** Model filter; empty means all models. */
  modelFilter = '';

  editingId: number | null = null;
  /** True while the new/edit form is open as a modal dialog. */
  modalOpen = false;
  form: Partial<InspectionTemplate> = this.emptyForm();

  /** Types of the central registry (name + Modreska code). */
  registryTypes: AircraftTypeOption[] = [];
  typeLabel(option: AircraftTypeOption): string { return aircraftTypeLabel(option); }

  /** Template row being applied to an aircraft. */
  applyingTemplate: InspectionTemplate | null = null;
  /** True while the apply-to-aircraft form is open as a modal dialog. */
  applyModalOpen = false;
  applyAssetId: number | null = null;
  applyError = '';

  constructor(private language: LanguageService, private unitItemService: UnitItemService,
              private programService: ProgramService,
              private componentService: ComponentService) { }

  ngOnInit(): void {
    this.load();
    this.programService.getInspectionItems().subscribe(list => this.items = list);
    this.programService.getReferences().subscribe(list => this.references = list);
    this.unitItemService.getUnitItems().subscribe(list => this.assets = list);
    this.componentService.getAircraftTypes().subscribe(
      types => { this.registryTypes = aircraftTypeOptions(types); },
      () => { /* Registry unavailable: fleet types below still work. */ }
    );
  }

  load(): void {
    this.loading = true;
    this.programService.getInspectionTemplates(this.modelFilter || undefined).subscribe(
      list => { this.templates = list; this.page = 1; this.loading = false; },
      () => { this.error = 'Failed to load inspection templates.'; this.loading = false; }
    );
  }

  /**
   * Helicopter models for the filter and the form: every type of the
   * central registry (so a newly defined type can get templates
   * before its first helicopter exists), plus any fleet type that is
   * not in the registry yet.
   */
  get models(): AircraftTypeOption[] {
    const byName = new Map<string, AircraftTypeOption>();
    for (const t of this.registryTypes) { byName.set(t.name, t); }
    for (const a of this.assets) {
      if (a.type && !byName.has(a.type)) { byName.set(a.type, { name: a.type, code: '' }); }
    }
    return Array.from(byName.values())
      .sort((x, y) => x.name.localeCompare(y.name));
  }

  /** Current page of the templates grid. */
  get pagedTemplates(): InspectionTemplate[] {
    return this.templates.slice((this.page - 1) * this.pageSize, this.page * this.pageSize);
  }

  onPageChange(p: number): void { this.page = p; }

  onPageSizeChange(size: number): void { this.pageSize = size; this.page = 1; }

  onModelFilterChange(): void { this.load(); }

  emptyForm(): Partial<InspectionTemplate> {
    return {
      helicopterModel: null, inspectionItemId: null, referenceCode: null,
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

  startEdit(t: InspectionTemplate): void {
    this.editingId = t.id;
    this.form = { ...t };
    this.saved = '';
    this.modalOpen = true;
  }

  cancel(): void {
    this.editingId = null;
    this.form = this.emptyForm();
    this.modalOpen = false;
  }

  /** Frequency/reference left blank fall back to the inspection item. */
  save(): void {
    this.error = '';
    this.saved = '';
    const payload = {
      ...this.form,
      referenceCode: (this.form.referenceCode || '').trim() || null
    };
    const req = this.editingId != null ? this.programService.updateInspectionTemplate(this.editingId, payload)
      : this.programService.createInspectionTemplate(payload);
    req.subscribe(
      () => { this.saved = 'Inspection template saved.'; this.cancel(); this.load(); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to save inspection template.'; }
    );
  }

  deleteTemplate(t: InspectionTemplate): void {
    if (!this.language.confirm('Delete the template for model ' + t.helicopterModel + ' ("' + t.itemDescription + '")?')) { return; }
    this.error = '';
    this.saved = '';
    this.programService.deleteInspectionTemplate(t.id).subscribe(
      () => { this.saved = 'Inspection template deleted.'; this.load(); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to delete inspection template.'; }
    );
  }

  startApply(t: InspectionTemplate): void {
    this.applyingTemplate = t;
    this.applyAssetId = null;
    this.applyError = '';
    this.saved = '';
    this.applyModalOpen = true;
  }

  cancelApply(): void {
    this.applyingTemplate = null;
    this.applyAssetId = null;
    this.applyModalOpen = false;
  }

  /** Apply the template row to the chosen aircraft (CH-38). */
  apply(): void {
    if (this.applyingTemplate == null || this.applyAssetId == null) { return; }
    this.applyError = '';
    this.programService.applyInspectionTemplate(this.applyingTemplate.id, this.applyAssetId).subscribe(
      result => {
        this.saved = 'Template applied: ' + result.created + ' inspection(s) created, '
          + result.skipped + ' skipped (already exists for this aircraft).';
        this.cancelApply();
      },
      err => { this.applyError = (err && err.error && err.error.message) || 'Failed to apply template.'; }
    );
  }

  /** Frequency as a short text: hours/days/weeks/months/years, whichever is set. */
  frequencyText(t: InspectionTemplate): string {
    const bits: string[] = [];
    if (t.frequencyHours != null) { bits.push(t.frequencyHours + 'h'); }
    if (t.frequencyDays != null) { bits.push(t.frequencyDays + 'd'); }
    if (t.frequencyWeek != null) { bits.push(t.frequencyWeek + 'w'); }
    if (t.frequencyMonth != null) { bits.push(t.frequencyMonth + 'mo'); }
    if (t.frequencyYear != null) { bits.push(t.frequencyYear + 'y'); }
    return bits.length ? bits.join(' / ') : '—';
  }
}
