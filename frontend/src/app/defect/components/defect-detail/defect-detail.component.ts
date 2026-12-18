import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';

import { DefectDetail, DefectSymbolHistory, RelatedAction, TiFinding } from '../../model/defect.model';
import { DefectService } from '../../service/defect.service';

@Component({
  selector: 'app-defect-detail',
  templateUrl: './defect-detail.component.html',
  styleUrls: ['./defect-detail.component.css']
})
export class DefectDetailComponent implements OnInit {
  detail: DefectDetail | null = null;
  symbolHistory: DefectSymbolHistory[] = [];
  loading = false;
  error = '';
  notice = '';

  /** DA Form 2408-13-1, Table 1-8 "Maintenance Action Code" (DA Pam 95-4). No "V" code. */
  actionCodes = [
    { value: 'A', label: 'A — Replaced' }, { value: 'B', label: 'B — Adjusted' },
    { value: 'C', label: 'C — Repaired' }, { value: 'D', label: 'D — Manufacture/Fabrication' },
    { value: 'E', label: 'E — Services' }, { value: 'F', label: 'F — Initial Inspection' },
    { value: 'G', label: 'G — Final Inspection' }, { value: 'H', label: 'H — MWO/RSN Applied' },
    { value: 'I', label: 'I — Corrosion Removal/Clean/Wash' }, { value: 'J', label: 'J — Tested' },
    { value: 'K', label: 'K — In Process Inspection' }, { value: 'L', label: 'L — Removed and Reinstalled' },
    { value: 'M', label: 'M — Checked NRTS' }, { value: 'N', label: 'N — Checked–Not Repairable' },
    { value: 'O', label: 'O — Overhauled/Rebuilt/Remanufactured' }, { value: 'P', label: 'P — Checked–Serviceable' },
    { value: 'Q', label: 'Q — MWO/RSN Removal' }, { value: 'R', label: 'R — Removed' },
    { value: 'S', label: 'S — Installed' }, { value: 'T', label: 'T — SOF/ASAM/TB SOU/TB Compliance' },
    { value: 'U', label: 'U — Decontamination' }, { value: 'W', label: 'W — Hour Meter Change' },
    { value: 'X', label: 'X — Gun Change' }, { value: 'Y', label: 'Y — Special Mission Alteration Apply/Applied' },
    { value: '1', label: '1 — Servicing–Scheduled' }, { value: '2', label: '2 — Servicing–Unscheduled' },
    { value: '3', label: '3 — PMD/PMS/PMS-1' }, { value: '4', label: '4 — Maintenance Test Flight/MOC' },
    { value: '5', label: '5 — Periodic/Phase/PPM Inspection' }, { value: '6', label: '6 — Special Inspection' },
    { value: '7', label: '7 — Ground Handling' }, { value: '8', label: '8 — SAMS Unique Code' },
    { value: '9', label: '9 — Modification by Replacement' }
  ];

  inspectionContexts = [
    { value: 'ACCEPTANCE', label: 'Acceptance' },
    { value: 'PHASE_COMPLETION', label: 'Phase Completion' },
    { value: 'TRANSFER', label: 'Transfer' },
    { value: 'ACCIDENT_COMBAT_NATURAL', label: 'Accident / Combat / Natural' },
    { value: 'DEPOT_ENTRY', label: 'Depot Entry' },
    { value: 'DEPOT_COMPLETION', label: 'Depot Completion' },
    { value: 'IN_PROCESS_FINAL', label: 'In-Process / Final' },
    { value: 'IN_SHOP_COMPONENT_REPAIR', label: 'In-Shop Component Repair' }
  ];

  correctForm: any = { actionCode: 'C', actionText: '', correctedBy: '', category: 'F', manHours: null, correctedDate: '', tiPid: '', tiManHours: null, inspOk: false };
  deferForm: any = { reasonForDelay: '', authorisedBy: '', reEnterByDate: '', transferredBy: '', reasonType: '' };
  /** Phase D (CH-23): TI symbol assignment — symbol, TI PID, date (defaults to today). */
  symbolForm: any = { symbol: 'DASH', tiPid: '', date: '' };
  symbols = [
    { value: 'X', label: 'X — Grounded / No Flight' },
    { value: 'CIRCLED_X', label: 'Circled X — Flight with Restrictions' },
    { value: 'DASH', label: 'Dash — Red -' },
    { value: 'DIAGONAL', label: 'Diagonal — Red /' }
  ];
  carryForm: any = { reason: '', carriedFromDate: '' };
  actionForm: Partial<RelatedAction> = { relatedActionText: '', actionText: '', performerPid: '', category: 'F', mmh: null, staInitialled: false, satisfactory: null };
  tiForm: Partial<TiFinding> = { organization: '', typeInspection: '', inspectionContext: 'IN_PROCESS_FINAL', findings: '', tiPid: '', tiManHours: null, inspOk: false };

  constructor(private route: ActivatedRoute, private router: Router, private defectService: DefectService) { }

  ngOnInit(): void {
    this.load();
  }

  load(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.loading = true;
    this.defectService.getDefect(id).subscribe(
      d => { this.detail = d; this.symbolForm.symbol = d.defect.statusSymbol || 'DASH'; this.loading = false; },
      () => { this.error = 'Failed to load defect.'; this.loading = false; }
    );
    this.defectService.getSymbolHistory(id).subscribe(
      h => { this.symbolHistory = h; },
      () => { this.symbolHistory = []; }
    );
  }

  get d() { return this.detail ? this.detail.defect : null; }

  get isOpen(): boolean {
    return this.d && (this.d.status === 'OPEN' || this.d.status === 'IN_PROGRESS' || this.d.status === 'DEFERRED');
  }

  get needsTi(): boolean {
    return this.d && (this.d.statusSymbol === 'X' || this.d.statusSymbol === 'CIRCLED_X');
  }

  totalRelatedMmh(): number {
    if (!this.detail) { return 0; }
    return this.detail.relatedActions.reduce((s, a) => s + (a.mmh || 0), 0);
  }

  saveCorrect(): void {
    this.error = ''; this.notice = '';
    this.defectService.correctDefect(this.d.id, this.correctForm).subscribe(
      () => { this.notice = 'Fault corrected (Part II recorded).'; this.load(); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to correct fault.'; }
    );
  }

  saveDefer(): void {
    this.error = ''; this.notice = '';
    const payload = { ...this.deferForm };
    if (!payload.reasonType) { delete payload.reasonType; }
    this.defectService.deferDefect(this.d.id, payload).subscribe(
      () => { this.notice = 'Fault deferred to DA Form 2408-14-1 (status IN-14).'; this.load(); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to defer fault.'; }
    );
  }

  saveSymbol(): void {
    this.error = ''; this.notice = '';
    const payload = { ...this.symbolForm };
    if (!payload.date) { delete payload.date; }
    this.defectService.assignDefectSymbol(this.d.id, payload).subscribe(
      () => { this.notice = 'Status symbol assigned by TI ' + this.symbolForm.tiPid + '.'; this.load(); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to assign symbol.'; }
    );
  }

  createWorkOrder(): void {
    this.error = ''; this.notice = '';
    this.defectService.createWorkOrderForDefect(this.d.id).subscribe(
      wo => { this.notice = 'Work order ' + wo.woNumber + ' created (DRAFT).'; this.router.navigate(['/work-orders', wo.id]); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to create work order.'; }
    );
  }

  saveCarryForward(): void {
    this.error = ''; this.notice = '';
    this.defectService.carryForwardDefect(this.d.id, this.carryForm).subscribe(
      next => { this.notice = 'Fault carried forward (CF). New fault #' + next.id + ' opened.'; this.router.navigate(['/defects', next.id]); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to carry forward fault.'; }
    );
  }

  reEnter(deferredFaultId: number): void {
    this.error = ''; this.notice = '';
    this.defectService.reEnterDeferredFault(deferredFaultId).subscribe(
      next => { this.notice = 'Fault re-entered on the current -13-1 as fault #' + next.id + '.'; this.router.navigate(['/defects', next.id]); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to re-enter fault.'; }
    );
  }

  saveRelatedAction(): void {
    this.error = '';
    this.defectService.addRelatedAction(this.d.id, this.actionForm).subscribe(
      () => { this.actionForm = { relatedActionText: '', actionText: '', performerPid: '', category: 'F', mmh: null, staInitialled: false, satisfactory: null }; this.load(); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to add related action.'; }
    );
  }

  saveTiFinding(): void {
    this.error = '';
    this.defectService.addTiFinding(this.d.id, this.tiForm).subscribe(
      () => { this.tiForm = { organization: '', typeInspection: '', inspectionContext: 'IN_PROCESS_FINAL', findings: '', tiPid: '', tiManHours: null, inspOk: false }; this.load(); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to add TI finding.'; }
    );
  }
}
