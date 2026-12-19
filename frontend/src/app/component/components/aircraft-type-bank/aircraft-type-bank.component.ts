import { Component, OnInit } from '@angular/core';

import { AircraftType, PartCatalogItem } from '../../model/component.model';
import { ComponentService } from '../../service/component.service';
import { LanguageService } from '../../../shared/i18n/language.service';

/**
 * Aircraft types & parts bank: each type is defined once with its
 * unique 10-digit Modreska code, and the parts of that type are
 * defined in its bank. Sub-assembly parts attached to a helicopter
 * are picked from this bank and given a unique serial.
 */
@Component({
  selector: 'app-aircraft-type-bank',
  templateUrl: './aircraft-type-bank.component.html',
  styleUrls: ['./aircraft-type-bank.component.css']
})
export class AircraftTypeBankComponent implements OnInit {
  types: AircraftType[] = [];
  catalog: PartCatalogItem[] = [];
  loading = false;
  error = '';
  saved = '';

  typeForm: Partial<AircraftType> = this.emptyTypeForm();
  editingTypeId: number | null = null;

  /** Modreska code of the type whose parts bank is shown. */
  selectedTypeCode = '';
  catalogForm: Partial<PartCatalogItem> = this.emptyCatalogForm();
  editingCatalogId: number | null = null;

  constructor(private componentService: ComponentService,
              private language: LanguageService) { }

  ngOnInit(): void {
    this.loadTypes();
  }

  loadTypes(): void {
    this.loading = true;
    this.componentService.getAircraftTypes().subscribe(
      list => {
        this.types = list;
        this.loading = false;
        if (list.length > 0
            && !list.some(t => t.code === this.selectedTypeCode)) {
          this.selectedTypeCode = list[0].code;
        }
        this.loadCatalog();
      },
      () => { this.error = 'Failed to load aircraft types.'; this.loading = false; }
    );
  }

  loadCatalog(): void {
    if (!this.selectedTypeCode) { this.catalog = []; return; }
    this.componentService.getPartCatalog(this.selectedTypeCode).subscribe(
      list => this.catalog = list,
      () => { this.error = 'Failed to load parts bank.'; }
    );
  }

  onTypeSelect(): void {
    this.cancelCatalog();
    this.loadCatalog();
  }

  emptyTypeForm(): Partial<AircraftType> {
    return { code: '', name: '', manufacturer: '', role: '', engineCount: null, description: '' };
  }

  startEditType(t: AircraftType): void {
    this.editingTypeId = t.id;
    this.typeForm = { code: t.code, name: t.name,
      manufacturer: t.manufacturer || '', role: t.role || '',
      engineCount: t.engineCount, description: t.description || '' };
    this.error = ''; this.saved = '';
  }

  cancelType(): void {
    this.editingTypeId = null;
    this.typeForm = this.emptyTypeForm();
  }

  saveType(): void {
    this.error = ''; this.saved = '';
    const editing = this.types.find(t => t.id === this.editingTypeId);
    const previousCode = editing ? editing.code : '';
    const req = this.editingTypeId != null
      ? this.componentService.updateAircraftType(this.editingTypeId, this.typeForm)
      : this.componentService.createAircraftType(this.typeForm);
    req.subscribe(
      savedType => {
        this.saved = 'Aircraft type saved.';
        // A Modreska code change carries the parts bank with it:
        // keep showing the bank of the same type under its new code.
        if (previousCode && this.selectedTypeCode === previousCode
            && savedType && savedType.code) {
          this.selectedTypeCode = savedType.code;
        }
        this.cancelType();
        this.loadTypes();
      },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to save aircraft type.'; }
    );
  }

  deleteType(t: AircraftType): void {
    if (!this.language.confirm('Delete aircraft type "' + t.name + '" (' + t.code + ')?')) { return; }
    this.componentService.deleteAircraftType(t.id).subscribe(
      () => {
        if (this.selectedTypeCode === t.code) { this.selectedTypeCode = ''; }
        this.loadTypes();
      },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to delete aircraft type.'; }
    );
  }

  emptyCatalogForm(): Partial<PartCatalogItem> {
    return { aircraftTypeCode: this.selectedTypeCode, partNumber: '', nomenclature: '',
             manufacturer: '', lifeLimitHours: null, lifeLimitCycles: null,
             assemblyName: '', position: '' };
  }

  startEditCatalog(i: PartCatalogItem): void {
    this.editingCatalogId = i.id;
    this.catalogForm = { ...i, manufacturer: i.manufacturer || '',
      assemblyName: i.assemblyName || '', position: i.position || '' };
    this.error = ''; this.saved = '';
  }

  cancelCatalog(): void {
    this.editingCatalogId = null;
    this.catalogForm = this.emptyCatalogForm();
  }

  saveCatalog(): void {
    this.error = ''; this.saved = '';
    const payload = { ...this.catalogForm, aircraftTypeCode: this.selectedTypeCode,
                      manufacturer: this.catalogForm.manufacturer || null,
                      assemblyName: this.catalogForm.assemblyName || null,
                      position: this.catalogForm.position || null };
    const req = this.editingCatalogId != null
      ? this.componentService.updatePartCatalogItem(this.editingCatalogId, payload)
      : this.componentService.createPartCatalogItem(payload);
    req.subscribe(
      () => { this.saved = 'Bank part saved.'; this.cancelCatalog(); this.loadCatalog(); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to save bank part.'; }
    );
  }

  deleteCatalog(i: PartCatalogItem): void {
    if (!this.language.confirm('Delete bank part "' + i.nomenclature + '" (' + i.partNumber + ')?')) { return; }
    this.componentService.deletePartCatalogItem(i.id).subscribe(
      () => this.loadCatalog(),
      err => { this.error = (err && err.error && err.error.message) || 'Failed to delete bank part.'; }
    );
  }
}
