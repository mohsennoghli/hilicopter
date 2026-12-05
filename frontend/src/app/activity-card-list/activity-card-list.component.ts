import { Component, OnInit } from '@angular/core';

import { ActivityCard, ApiService } from '../api.service';

@Component({
  selector: 'app-activity-card-list',
  templateUrl: './activity-card-list.component.html',
  styleUrls: ['./activity-card-list.component.css']
})
export class ActivityCardListComponent implements OnInit {
  cards: ActivityCard[] = [];
  loading = false;
  error = '';
  saved = '';

  editingId: number | null = null;
  form: Partial<ActivityCard> = this.emptyForm();

  sources = ['AMP', 'OEM_MANUAL', 'AD', 'SB', 'OPERATOR'];

  constructor(private api: ApiService) { }

  ngOnInit(): void {
    this.load();
  }

  load(): void {
    this.loading = true;
    this.api.getActivityCards().subscribe(
      list => { this.cards = list; this.loading = false; },
      () => { this.error = 'Failed to load activity cards.'; this.loading = false; }
    );
  }

  emptyForm(): Partial<ActivityCard> {
    return { taskNumber: '', ataChapter: '', title: '', description: '', reference: '', estManHours: null, source: 'AMP' };
  }

  startCreate(): void {
    this.editingId = null;
    this.form = this.emptyForm();
    this.saved = '';
  }

  startEdit(card: ActivityCard): void {
    this.editingId = card.id;
    this.form = { ...card };
    this.saved = '';
  }

  cancel(): void {
    this.editingId = null;
    this.form = this.emptyForm();
  }

  save(): void {
    this.error = '';
    this.saved = '';
    const req = this.form.id != null ? this.api.updateActivityCard(this.form.id, this.form)
      : this.api.createActivityCard(this.form);
    req.subscribe(
      () => { this.saved = 'Activity card saved.'; this.cancel(); this.load(); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to save activity card.'; }
    );
  }
}
