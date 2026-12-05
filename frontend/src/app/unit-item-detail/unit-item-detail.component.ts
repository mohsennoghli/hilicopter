import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';

import { ActivityCard, AdSbRecord, ApiService, Assembly, HistoryRecord, Inspection, LogbookEntry, MaintenanceProgram, Modification, UnitItemDetail } from '../api.service';

@Component({
  selector: 'app-unit-item-detail',
  templateUrl: './unit-item-detail.component.html',
  styleUrls: ['./unit-item-detail.component.css']
})
export class UnitItemDetailComponent implements OnInit {
  item: UnitItemDetail | null = null;
  logbook: LogbookEntry[] = [];
  history: HistoryRecord[] = [];
  programs: MaintenanceProgram[] = [];
  inspections: Inspection[] = [];
  modifications: Modification[] = [];
  directives: AdSbRecord[] = [];
  activityCards: ActivityCard[] = [];
  loading = false;
  error = '';
  activeTab: 'logbook' | 'history' = 'logbook';

  constructor(private route: ActivatedRoute, private api: ApiService) { }

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.loading = true;
    this.api.getUnitItem(id).subscribe(
      item => { this.item = item; this.loading = false; },
      () => { this.error = 'Failed to load asset.'; this.loading = false; }
    );
    this.api.getLogbook(id).subscribe(entries => this.logbook = entries);
    this.api.getHistory(id).subscribe(records => this.history = records);
    this.api.getPrograms(id).subscribe(list => this.programs = list);
    this.api.getInspections(id).subscribe(list => this.inspections = list);
    this.api.getModifications(id).subscribe(list => this.modifications = list);
    this.api.getDirectives(id).subscribe(list => this.directives = list);
    this.api.getActivityCards().subscribe(list => this.activityCards = list);
  }

  /** Title of the activity card a program (-16) comes from. */
  cardTitle(activityCardId: number): string {
    const card = this.activityCards.find(c => c.id === activityCardId);
    return card ? card.taskNumber + ' — ' + card.title : '';
  }

  /** Photo for the asset type; all seed assets are UH-60s for now. */
  imageFor(item: { type: string }): string {
    return 'assets/images/uh-60l.jpg';
  }

  setTab(tab: 'logbook' | 'history'): void {
    this.activeTab = tab;
  }

  statusClass(status: string): string {
    switch ((status || '').toUpperCase()) {
      case 'SERVICEABLE': case 'ACTIVE': return 'badge-success';
      case 'AOG': case 'UNSERVICEABLE': return 'badge-danger';
      case 'MAINTENANCE': return 'badge-warning';
      default: return '';
    }
  }

  programStatusClass(status: string): string {
    switch ((status || '').toUpperCase()) {
      case 'DUE': case 'OVERDUE': return 'badge-danger';
      case 'DUE SOON': return 'badge-warning';
      case 'OK': return 'badge-success';
      default: return '';
    }
  }
}
