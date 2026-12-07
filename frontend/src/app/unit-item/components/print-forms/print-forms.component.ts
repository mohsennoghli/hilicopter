import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { forkJoin } from 'rxjs';

import { HistoryRecord, LogbookEntry, UnitItemDetail, Assembly, Engine } from '../../model/unit-item.model';
import { Defect, DeferredFault, Form13Record, MostSerious, RecurringDefect } from '../../../defect/model/defect.model';
import { TestRecord, WorkOrder } from '../../../work-order/model/work-order.model';
import { AdSbRecord, Inspection, MaintenanceProgram, Modification } from '../../../program/model/program.model';
import { FlightRecord } from '../../../flight/model/flight.model';
import { Cannibalization, CarryForward, LifeExtension, PartItem } from '../../../component/model/component.model';
import { UnitItemService } from '../../service/unit-item.service';
import { DefectService } from '../../../defect/service/defect.service';
import { WorkOrderService } from '../../../work-order/service/work-order.service';
import { ProgramService } from '../../../program/service/program.service';
import { FlightService } from '../../../flight/service/flight.service';
import { ComponentService } from '../../../component/service/component.service';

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
  /** OPEN Form -13 records of this asset, newest first — the 2408-13
   *  sheet prints each open record with all its defects. */
  form13s: Form13Record[] = [];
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
  /** Serialized parts installed on this asset (DA 2408-17 inventory sheet). */
  parts: PartItem[] = [];
  /** Engines of this asset, one record per engine serial (DA 2408-19 sheet). */
  engines: Engine[] = [];
  loading = false;
  error = '';

  constructor(private route: ActivatedRoute, private unitItemService: UnitItemService, private defectService: DefectService, private workOrderService: WorkOrderService, private programService: ProgramService, private flightService: FlightService, private componentService: ComponentService) { }

  ngOnInit(): void {
    this.assetId = Number(this.route.snapshot.paramMap.get('id'));
    this.loading = true;
    this.defectService.getForm13ByAsset(this.assetId).subscribe(
      list => { this.form13s = list || []; },
      () => { this.form13s = []; }
    );
    forkJoin({
      item: this.unitItemService.getUnitItem(this.assetId),
      logbook: this.unitItemService.getLogbook(this.assetId),
      history: this.unitItemService.getHistory(this.assetId),
      defects: this.defectService.getDefects(),
      recurring: this.defectService.getRecurringDefects(),
      deferredFaults: this.defectService.getDeferredFaults(this.assetId),
      flightRecords: this.flightService.getFlightRecords(this.assetId),
      workOrders: this.workOrderService.getWorkOrders(),
      programs: this.programService.getPrograms(this.assetId),
      inspections: this.programService.getInspections(this.assetId),
      modifications: this.programService.getModifications(this.assetId),
      cannibalizations: this.componentService.getCannibalizations(this.assetId),
      carryForwards: this.componentService.getCarryForwards(this.assetId),
      testRecords: this.workOrderService.getTestRecords(),
      lifeExtensions: this.componentService.getLifeExtensions(undefined, this.assetId),
      directives: this.programService.getDirectives(this.assetId),
      mostSerious: this.defectService.getMostSerious(this.assetId),
      parts: this.componentService.getParts(this.assetId),
      engines: this.unitItemService.getEngines(this.assetId)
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
        this.parts = data.parts;
        this.engines = (data.engines || []).slice().sort((a, b) => a.engineNumber - b.engineNumber);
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

  /** One defect's disposition on its Form -13. */
  disposition(d: Defect): string {
    const s = (d.status || '').toUpperCase();
    if (s === 'IN_14') { return 'Transferred to -14'; }
    if (s === 'CARRIED_FORWARD') {
      return d.carriedForwardToForm13Id
        ? 'Carried forward to Form 13 #' + d.carriedForwardToForm13Id : 'Carried Forward';
    }
    if (s === 'CLOSED') {
      return d.workOrderNumber ? 'Corrected via ' + d.workOrderNumber : 'Closed';
    }
    return 'Open — not yet dispositioned';
  }

  /** Crew of a flight record as "ROLE: Name; ROLE: Name" (CH-39 print sheet). */
  crewText(f: FlightRecord): string {
    if (!f.crew || f.crew.length === 0) { return '—'; }
    return f.crew.map(c => c.role + ': ' + c.name).join('; ');
  }

  /** Assemblies of this asset flattened from the tree, with depth for indentation (DA 2408-17). */
  get flatAssemblies(): { assembly: Assembly; depth: number }[] {
    const out: { assembly: Assembly; depth: number }[] = [];
    const walk = (list: Assembly[], depth: number): void => {
      for (const a of list || []) {
        out.push({ assembly: a, depth });
        walk(a.children || [], depth + 1);
      }
    };
    walk(this.item ? this.item.assemblies : [], 0);
    return out;
  }

  /** Engine position label, e.g. "No. 1" (DA 2408-19). */
  enginePosition(e: Engine): string {
    return 'No. ' + e.engineNumber;
  }
}
