import { Component, Input } from '@angular/core';

import { FormHelp } from '../../model/help.model';
import { HelpService } from '../../service/help.service';

/**
 * Shared Help button: one button per page, opening a modal with the
 * admin-written help text for the page's form code. No help has been
 * written yet when the backend answers 404 for the code.
 */
@Component({
  selector: 'app-help-button',
  templateUrl: './help-button.component.html',
  styleUrls: ['./help-button.component.css']
})
export class HelpButtonComponent {
  @Input() formCode = '';

  /** True while the help modal is open. */
  modalOpen = false;
  loading = false;
  help: FormHelp | null = null;
  error = '';

  constructor(private helpService: HelpService) { }

  open(): void {
    this.modalOpen = true;
    this.loading = true;
    this.help = null;
    this.error = '';
    this.helpService.getByCode(this.formCode).subscribe(
      help => { this.help = help; this.loading = false; },
      err => {
        this.loading = false;
        this.error = err && err.status === 404
          ? 'No help has been written for this form yet.'
          : 'Failed to load help.';
      }
    );
  }

  close(): void {
    this.modalOpen = false;
    this.loading = false;
    this.help = null;
    this.error = '';
  }
}
