import { Component, OnInit } from '@angular/core';

import { ActivityCard } from '../../model/program.model';
import { ProgramService } from '../../service/program.service';

@Component({
  selector: 'app-activity-card-list',
  templateUrl: './activity-card-list.component.html',
  styleUrls: ['./activity-card-list.component.css']
})
export class ActivityCardListComponent implements OnInit {
  cards: ActivityCard[] = [];
  /** Pagination over the activity cards grid (page size 20 by default). */
  page = 1;
  pageSize = 20;
  loading = false;
  error = '';
  saved = '';

  editingId: number | null = null;
  /** True while the new/edit form is open as a modal dialog. */
  modalOpen = false;
  form: Partial<ActivityCard> = this.emptyForm();

  sources = ['AMP', 'OEM_MANUAL', 'AD', 'SB', 'OPERATOR'];
  types = ['Bell 214A', 'AH-1J', 'CH-47C', 'AB-206', 'Bell 212', 'AB-205',
    'Mi-17', 'Mi-171', 'Shahed 285', 'Shahed 278', 'SH-3D', 'RH-53D', 'Mi-24', 'Mi-28NE'];
  typeFilter = '';
  get filteredCards(): ActivityCard[] {
    return this.typeFilter ? this.cards.filter(c => c.aircraftType === this.typeFilter) : this.cards;
  }

  constructor(private programService: ProgramService) { }

  ngOnInit(): void {
    this.load();
  }

  load(): void {
    this.loading = true;
    this.programService.getActivityCards().subscribe(
      list => { this.cards = list; this.page = 1; this.loading = false; },
      () => { this.error = 'Failed to load activity cards.'; this.loading = false; }
    );
  }

  /** Current page of the activity cards grid. */
  get pagedCards(): ActivityCard[] {
    return this.filteredCards.slice((this.page - 1) * this.pageSize, this.page * this.pageSize);
  }

  onPageChange(p: number): void { this.page = p; }

  onPageSizeChange(size: number): void { this.pageSize = size; this.page = 1; }

  emptyForm(): Partial<ActivityCard> {
    return { taskNumber: '', ataChapter: '', title: '', description: '', reference: '', estManHours: null, source: 'AMP', aircraftType: 'Bell 214A' };
  }

  startCreate(): void {
    this.editingId = null;
    this.form = this.emptyForm();
    this.saved = '';
    this.modalOpen = true;
  }

  startEdit(card: ActivityCard): void {
    this.editingId = card.id;
    this.form = { ...card };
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
    const req = this.form.id != null ? this.programService.updateActivityCard(this.form.id, this.form)
      : this.programService.createActivityCard(this.form);
    req.subscribe(
      () => { this.saved = 'Activity card saved.'; this.cancel(); this.load(); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to save activity card.'; }
    );
  }
}
