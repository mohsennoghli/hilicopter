import { Component, OnInit } from '@angular/core';
import { Router, ActivatedRoute } from '@angular/router';

import { UnitItem } from '../../../unit-item/model/unit-item.model';
import { DefectRequest } from '../../model/defect.model';
import { WorkOrder } from '../../../work-order/model/work-order.model';
import { UnitItemService } from '../../../unit-item/service/unit-item.service';
import { DefectService } from '../../service/defect.service';
import { WorkOrderService } from '../../../work-order/service/work-order.service';

@Component({
  selector: 'app-defect-form',
  templateUrl: './defect-form.component.html',
  styleUrls: ['./defect-form.component.css']
})
export class DefectFormComponent implements OnInit {
  assets: UnitItem[] = [];
  workOrders: WorkOrder[] = [];
  loading = false;
  error = '';

  form: DefectRequest = this.emptyForm();

  /** Asset id passed from an aircraft's Log Book (?assetId=): the form
   *  preselects that aircraft, and after saving it returns to its
   *  detail page instead of the global defects list. */
  returnAssetId: number | null = null;

  /** Status symbols (DA Pam 95-4): once entered a symbol is never erased;
   *  it can only be raised in severity, never lowered. */
  symbols = [
    { value: 'X', label: 'X — Grounded / No Flight' },
    { value: 'CIRCLED_X', label: 'Circled X — Flight with Restrictions' },
    { value: 'DASH', label: 'Dash — Unknown Status / Inspection Required' },
    { value: 'DIAGONAL', label: 'Diagonal — Known Non-Urgent Defect' }
  ];

  /** DA Form 2408-13-1, Table 1-4 "When Discovered" (DA Pam 95-4, Sep 2026). */
  whenDiscoveredCodes = [
    { value: 'B', label: 'B — Handling' },
    { value: 'D', label: 'D — Depot Level Repair' },
    { value: 'E', label: 'E — Storage' },
    { value: 'G', label: 'G — Flight' },
    { value: 'H', label: 'H — Phase/PPM/Inspection' },
    { value: 'J', label: 'J — Calibration' },
    { value: 'K', label: 'K — Unscheduled Maintenance' },
    { value: 'L', label: 'L — Maintenance Oper Check' },
    { value: 'M', label: 'M — Maintenance Test Flight/Functional Check Flight' },
    { value: 'N', label: 'N — AOAP Results' },
    { value: 'O', label: 'O — Special Inspection' },
    { value: 'P', label: 'P — Diagnostic Test' },
    { value: 'Q', label: 'Q — Servicing' },
    { value: 'R', label: 'R — Rearmament' },
    { value: 'S', label: 'S — Reconfiguration' },
    { value: 'T', label: 'T — Pre Flight Inspection' },
    { value: 'U', label: 'U — Thru Flight Inspection' },
    { value: 'V', label: 'V — Post Flight Inspection' },
    { value: 'W', label: 'W — Acceptance Inspection' },
    { value: 'X', label: 'X — Daily/PMS Inspection' },
    { value: 'Y', label: 'Y — Intermediate Inspection' },
    { value: 'Z', label: 'Z — Periodic Inspection' }
  ];

  /** DA Form 2408-13-1, Table 1-5 "How Recognized" — only the 10 values
   *  confirmed by the Sep 2026 form extraction (full table unverified). */
  howRecognizedCodes = [
    { value: 'A', label: 'A — Aerodynamic/Vibration' },
    { value: 'B', label: 'B — Audio/Hearing' },
    { value: 'C', label: 'C — Standard Cockpit Instruments' },
    { value: 'D', label: 'D — Onboard Test Equipment' },
    { value: 'F', label: 'F — Ground Support Test Equipment' },
    { value: 'G', label: 'G — Visual' },
    { value: 'H', label: 'H — Odor' },
    { value: 'K', label: 'K — Feel' },
    { value: 'M', label: 'M — Off Aircraft Maintenance' },
    { value: 'O', label: 'O — Special Inspection' }
  ];

  /** DA Form 2408-13-1, Table 1-6 "Malfunction Effect" (DA Pam 95-4). */
  malfunctionEffects = [
    { value: 1, label: '1 — No Malfunction' },
    { value: 2, label: '2 — No Effect' },
    { value: 3, label: '3 — Partial Failure' },
    { value: 4, label: '4 — Reduced Performance' },
    { value: 5, label: '5 — Mission Abort' },
    { value: 6, label: '6 — Precautionary Landing' },
    { value: 7, label: '7 — Forced Landing' },
    { value: 8, label: '8 — Incident/Accident' },
    { value: 9, label: '9 — Off Aircraft Maintenance' }
  ];

  /** DA Form 2408-13-1, Table 1-7 "System Code" (DA Pam 95-4, Sep 2026). */
  systemCodes = [
    { value: 'A', label: 'A — Aircraft/UAS' },
    { value: 'E', label: 'E — Electrical' },
    { value: 'H', label: 'H — Hoist' },
    { value: 'O', label: 'O — Other' },
    { value: 'P', label: 'P — UAS Payload' },
    { value: 'U', label: 'U — UAS Ground Control Equip' },
    { value: 'W', label: 'W — Armament' }
  ];

  constructor(private router: Router, private route: ActivatedRoute, private unitItemService: UnitItemService, private defectService: DefectService, private workOrderService: WorkOrderService) { }

  ngOnInit(): void {
    const assetIdParam = this.route.snapshot.queryParamMap.get('assetId');
    const assetId = assetIdParam ? Number(assetIdParam) : NaN;
    if (Number.isFinite(assetId)) {
      this.form.assetId = assetId;
      this.returnAssetId = assetId;
    }
    this.loading = true;
    this.unitItemService.getUnitItems().subscribe(
      list => { this.assets = list; this.loading = false; },
      () => { this.error = 'Failed to load assets.'; this.loading = false; }
    );
    this.workOrderService.getWorkOrders().subscribe(list => this.workOrders = list);
  }

  emptyForm(): DefectRequest {
    return {
      assetId: null, title: '', description: '', ataChapter: '', statusSymbol: 'DIAGONAL',
      status: 'OPEN', reportedBy: '', flightHoursAtReport: null, flightCyclesAtReport: null,
      reportedDate: '', workOrderId: null,
      whenDiscovered: null, howRecognized: null, malfunctionEffect: null, systemCode: null,
      wuc: '', functionalGroupCode: '', delayReason: '', timeDiscovered: '', corrosionFlag: false,
      grounding: false
    };
  }

  /** Where Back (and a successful save) returns to: the aircraft's detail
   *  page when this form was opened from it, otherwise the defects list. */
  private returnTarget(): any[] {
    return this.returnAssetId != null ? ['/unit-items', this.returnAssetId] : ['/defects'];
  }

  /** Leave without saving. */
  goBack(): void {
    this.router.navigate(this.returnTarget());
  }

  save(): void {
    this.error = '';
    const payload: DefectRequest = { ...this.form, workOrderId: this.form.workOrderId || null, reportedDate: this.form.reportedDate || null };
    this.defectService.createDefect(payload).subscribe(
      () => {
        this.router.navigate(this.returnTarget());
      },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to register defect.'; }
    );
  }
}
