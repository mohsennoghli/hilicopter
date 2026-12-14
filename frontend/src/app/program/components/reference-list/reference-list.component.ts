import { Component, OnInit } from '@angular/core';

import { Reference } from '../../model/program.model';
import { ProgramService } from '../../service/program.service';
import { LanguageService } from '../../../shared/i18n/language.service';

@Component({
  selector: 'app-reference-list',
  templateUrl: './reference-list.component.html',
  styleUrls: ['./reference-list.component.css']
})
export class ReferenceListComponent implements OnInit {
  references: Reference[] = [];
  /** Pagination over the references grid (page size 20 by default). */
  page = 1;
  pageSize = 20;
  loading = false;
  error = '';
  saved = '';

  editingId: number | null = null;
  /** True while the new/edit form is open as a modal dialog. */
  modalOpen = false;
  form: Partial<Reference> = this.emptyForm();
  /** File chosen in the edit modal; uploaded after the metadata is saved. */
  chosenFile: File | null = null;
  /** Reference whose stored file is open in the viewer modal. */
  viewing: Reference | null = null;

  constructor(private language: LanguageService, private programService: ProgramService) { }

  ngOnInit(): void {
    this.load();
  }

  load(): void {
    this.loading = true;
    this.programService.getReferences().subscribe(
      list => { this.references = list; this.page = 1; this.loading = false; },
      () => { this.error = 'Failed to load references.'; this.loading = false; }
    );
  }

  /** Current page of the references grid. */
  get pagedReferences(): Reference[] {
    return this.references.slice((this.page - 1) * this.pageSize, this.page * this.pageSize);
  }

  onPageChange(p: number): void { this.page = p; }

  onPageSizeChange(size: number): void { this.pageSize = size; this.page = 1; }

  emptyForm(): Partial<Reference> {
    return { referenceCode: '', fileName: '', fileSummary: '' };
  }

  startCreate(): void {
    this.editingId = null;
    this.form = this.emptyForm();
    this.chosenFile = null;
    this.saved = '';
    this.modalOpen = true;
  }

  startEdit(r: Reference): void {
    this.editingId = r.id;
    this.form = { ...r };
    this.chosenFile = null;
    this.saved = '';
    this.modalOpen = true;
  }

  cancel(): void {
    this.editingId = null;
    this.form = this.emptyForm();
    this.chosenFile = null;
    this.modalOpen = false;
  }

  onFileChange(event: Event): void {
    const input = event.target as HTMLInputElement;
    this.chosenFile = input.files && input.files.length ? input.files[0] : null;
  }

  save(): void {
    this.error = '';
    this.saved = '';
    const req = this.editingId != null ? this.programService.updateReference(this.editingId, this.form)
      : this.programService.createReference(this.form);
    req.subscribe(
      saved => {
        if (this.chosenFile && saved.id != null) {
          const file = this.chosenFile;
          this.programService.uploadReferenceFile(saved.id, file).subscribe(
            () => { this.saved = 'Reference saved; file uploaded.'; this.cancel(); this.load(); },
            err => { this.error = (err && err.error && err.error.message) || 'Failed to upload file.'; }
          );
        } else {
          this.saved = 'Reference saved.';
          this.cancel();
          this.load();
        }
      },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to save reference.'; }
    );
  }

  /** Open the stored file in the in-app viewer (magic-byte checked there). */
  openViewer(r: Reference): void {
    this.viewing = r;
  }

  /** Delete only after confirmation, and only when the reference is unused (CH-36). */
  deleteReference(r: Reference): void {
    if (!this.language.confirm('Delete reference ' + r.referenceCode + '?')) { return; }
    this.error = '';
    this.saved = '';
    this.programService.deleteReference(r.id).subscribe(
      () => { this.saved = 'Reference deleted.'; this.load(); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to delete reference.'; }
    );
  }
}
