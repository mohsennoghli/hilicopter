import { Component, OnInit } from '@angular/core';

import { FORM_CODES, FormHelp } from '../../model/help.model';
import { HelpService } from '../../service/help.service';

/** One table row per form code, with its help text when one exists. */
interface FormHelpRow {
  code: string;
  label: string;
  help: FormHelp | null;
}

/**
 * Admin page for the form help texts: all 19 form codes in a table,
 * rows without help marked Missing, and an editor modal per row.
 * There is no delete — a help text is only ever written or rewritten.
 */
@Component({
  selector: 'app-form-help-list',
  templateUrl: './form-help-list.component.html',
  styleUrls: ['./form-help-list.component.css']
})
export class FormHelpListComponent implements OnInit {
  rows: FormHelpRow[] = [];
  loading = false;
  error = '';
  saved = '';

  /** True while the editor modal is open. */
  modalOpen = false;
  editingCode = '';
  editingLabel = '';
  formTitle = '';
  formBody = '';
  saving = false;

  constructor(private helpService: HelpService) { }

  ngOnInit(): void {
    this.load();
  }

  load(): void {
    this.loading = true;
    this.error = '';
    this.helpService.getAll().subscribe(
      list => {
        const byCode = new Map<string, FormHelp>();
        list.forEach(h => byCode.set(h.formCode, h));
        this.rows = FORM_CODES.map(f => ({ code: f.code, label: f.label, help: byCode.get(f.code) || null }));
        this.loading = false;
      },
      () => { this.error = 'Failed to load form help.'; this.loading = false; }
    );
  }

  startEdit(row: FormHelpRow): void {
    this.editingCode = row.code;
    this.editingLabel = row.label;
    this.formTitle = row.help && row.help.title ? row.help.title : '';
    this.formBody = row.help && row.help.body ? row.help.body : '';
    this.saved = '';
    this.error = '';
    this.modalOpen = true;
  }

  cancel(): void {
    this.modalOpen = false;
    this.editingCode = '';
    this.editingLabel = '';
    this.formTitle = '';
    this.formBody = '';
  }

  save(): void {
    this.error = '';
    this.saved = '';
    this.saving = true;
    this.helpService.save(this.editingCode, { title: this.formTitle, body: this.formBody }).subscribe(
      () => {
        this.saving = false;
        this.saved = 'Form help saved.';
        this.cancel();
        this.load();
      },
      err => {
        this.saving = false;
        this.error = (err && err.error && err.error.message) || 'Failed to save form help.';
      }
    );
  }
}
