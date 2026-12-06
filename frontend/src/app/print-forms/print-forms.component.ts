import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { forkJoin } from 'rxjs';

import {
  ApiService,
  AdSbRecord,
  Cannibalization,
  CarryForward,
  Defect,
  DeferredFault,
  FlightRecord,
  HistoryRecord,
  Inspection,
  LifeExtension,
  LogbookEntry,
  MaintenanceProgram,
  Modification,
  MostSerious,
  RecurringDefect,
  TestRecord,
  UnitItemDetail,
  WorkOrder
} from '../api.service';

/**
 * Print view for one asset: every standard DA 2408 form rendered as an
 * A4 paper sheet filled with the asset's real data. Output is the browser
 * print dialog (Print / Save as PDF); no PDF library is used.
 */
@Component({
  selector: 'app-print-forms',
  templateUrl: './print-forms.component.html',
  styleUrls: ['./print-forms.component.css']
})
export class PrintFormsComponent implements OnInit {
  assetId = 0;
  item: UnitItemDetail | null = null;
  logbook: LogbookEntry[] = [];
  history: HistoryRecord[] = [];
  defects: Defect[] = [];
  recurringDefects: RecurringDefect[] = [];
  /** -14-1 uncorrected faults of this asset (CH-40 print sheet). */
  deferredFaults: DeferredFault[] = [];
  /** Flight records of this asset (CH-39 print sheet, DA 2408-12). */
  flightRecords: FlightRecord[] = [];
  workOrders: WorkOrder[] = [];
  programs: MaintenanceProgram[] = [];
  inspections: Inspection[] = [];
  modifications: Modification[] = [];
  cannibalizations: Cannibalization[] = [];
  carryForwards: CarryForward[] = [];
  testRecords: TestRecord[] = [];
  lifeExtensions: LifeExtension[] = [];
  directives: AdSbRecord[] = [];
  mostSerious: MostSerious | null = null;
  loading = false;
  error = '';

  constructor(private route: ActivatedRoute, private api: ApiService) { }

  ngOnInit(): void {
    this.assetId = Number(this.route.snapshot.paramMap.get('id'));
    this.loading = true;
    forkJoin({
      item: this.api.getUnitItem(this.assetId),
      logbook: this.api.getLogbook(this.assetId),
      history: this.api.getHistory(this.assetId),
      defects: this.api.getDefects(),
      recurring: this.api.getRecurringDefects(),
      deferredFaults: this.api.getDeferredFaults(this.assetId),
      flightRecords: this.api.getFlightRecords(this.assetId),
      workOrders: this.api.getWorkOrders(),
      programs: this.api.getPrograms(this.assetId),
      inspections: this.api.getInspections(this.assetId),
      modifications: this.api.getModifications(this.assetId),
      cannibalizations: this.api.getCannibalizations(this.assetId),
      carryForwards: this.api.getCarryForwards(this.assetId),
      testRecords: this.api.getTestRecords(),
      lifeExtensions: this.api.getLifeExtensions(undefined, this.assetId),
      directives: this.api.getDirectives(this.assetId),
      mostSerious: this.api.getMostSerious(this.assetId)
    }).subscribe(
      data => {
        this.item = data.item;
        this.logbook = data.logbook;
        this.history = data.history;
        // Defects and work orders are listed globally by the API; keep only this asset's rows.
        this.defects = data.defects.filter(d => d.assetCode === data.item.code);
        this.workOrders = data.workOrders.filter(w => w.assetCode === data.item.code);
        this.recurringDefects = data.recurring.filter(r => r.assetId === this.assetId);
        this.deferredFaults = data.deferredFaults;
        this.flightRecords = data.flightRecords;
        this.programs = data.programs;
        this.inspections = data.inspections;
        this.modifications = data.modifications;
        this.cannibalizations = data.cannibalizations;
        this.carryForwards = data.carryForwards;
        const woIds = new Set(this.workOrders.map(w => w.id));
        this.testRecords = data.testRecords.filter(t => woIds.has(t.workOrderId));
        this.lifeExtensions = data.lifeExtensions;
        this.directives = data.directives;
        this.mostSerious = data.mostSerious;
        this.loading = false;
      },
      () => { this.error = 'Failed to load asset forms.'; this.loading = false; }
    );
  }

  print(): void {
    window.print();
  }

  /** Defects transferred to form -13 from a due -18/-16 item (CH-41): they carry a source. */
  get transferredDefects(): Defect[] {
    return this.defects.filter(d => d.sourceType);
  }

  /** Crew of a flight record as "ROLE: Name; ROLE: Name" (CH-39 print sheet). */
  crewText(f: FlightRecord): string {
    if (!f.crew || f.crew.length === 0) { return '—'; }
    return f.crew.map(c => c.role + ': ' + c.name).join('; ');
  }
}
