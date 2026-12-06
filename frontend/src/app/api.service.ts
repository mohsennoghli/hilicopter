import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface UnitItem {
  id: number;
  code: string;
  name: string;
  type: string;
  serialNumber: string;
  registration: string;
  status: string;
  totalHours: number;
  totalCycles: number;
  nextMaintenanceDue: string;
  openDefects: number;
}

export interface Assembly {
  id: number;
  name: string;
  assemblyType: string;
  position: string;
  code: string;
  children: Assembly[];
}

export interface UnitItemDetail extends UnitItem {
  assemblies: Assembly[];
}

export interface LogbookEntry {
  id: number;
  entryDate: string;
  entryType: string;
  description: string;
  flightHours: number;
  flightCycles: number;
  crsReference: string;
  createdBy: string;
}

export interface HistoryRecord {
  id: number;
  recordType: string;
  eventDate: string;
  description: string;
  hoursAtEvent: number;
  cyclesAtEvent: number;
  reference: string;
}

export interface Defect {
  id: number;
  assetCode: string;
  title: string;
  ataChapter: string;
  statusSymbol: string;
  status: string;
  reportedDate: string;
  assetId?: number;
  partId?: number;
  description?: string;
  reportedBy?: string;
  flightHoursAtReport?: number;
  flightCyclesAtReport?: number;
  workOrderId?: number;
  whenDiscovered?: string;
  howRecognized?: string;
  malfunctionEffect?: number;
  systemCode?: string;
  wuc?: string;
  functionalGroupCode?: string;
  delayReason?: string;
  timeDiscovered?: string;
  corrosionFlag?: boolean;
  actionCode?: string;
  actionText?: string;
  correctedBy?: string;
  correctingCategory?: string;
  correctingManHours?: number;
  correctedDate?: string;
  tiPid?: string;
  tiManHours?: number;
  inspOk?: boolean;
  sourceType?: string;
  sourceId?: number;
  grounding?: boolean;
  symbolAssignedBy?: string;
  symbolAssignedDate?: string;
}

export interface RelatedAction {
  id: number;
  defectId: number;
  lineNo: number;
  staSymbol: string;
  relatedActionText: string;
  actionText: string;
  performerPid: string;
  category: string;
  mmh: number;
  staInitialled: boolean;
  satisfactory: boolean;
  createdAt: string;
}

export interface TiFinding {
  id: number;
  defectId: number;
  organization: string;
  typeInspection: string;
  inspectionContext: string;
  findings: string;
  tiPid: string;
  tiManHours: number;
  inspOk: boolean;
  createdAt: string;
}

export interface DeferredFault {
  id: number;
  defectId: number;
  defectTitle: string;
  reasonForDelay: string;
  authorisedBy: string;
  authorisationDate: string;
  reEnterByDate: string;
  reEnteredFaultId: number;
  status: string;
  createdAt: string;
  observedDate?: string;
  transferredDate?: string;
  returnDate?: string;
  transferredBy?: string;
  reasonType?: string;
}

export interface DefectDetail {
  defect: Defect;
  relatedActions: RelatedAction[];
  tiFindings: TiFinding[];
  deferrals: DeferredFault[];
}

export interface MostSerious {
  assetId: number;
  assetCode: string;
  symbol: string;
  defectId: number;
  defectTitle: string;
}

export interface WorkOrderTaskLine {
  id: number;
  workOrderId: number;
  activityCardId: number;
  sequence: number;
  taskNumber: string;
  ataChapter: string;
  description: string;
  reference: string;
  estManHours: number;
  status: string;
}

export interface WorkOrderPart {
  id: number;
  workOrderId: number;
  partNumber: string;
  quantity: number;
  batchNumber: string;
  releaseCert: string;
  removedSerial: string;
  installedSerial: string;
}

export interface WorkOrderDetail {
  workOrder: WorkOrder;
  taskLines: WorkOrderTaskLine[];
  parts: WorkOrderPart[];
  defects: Defect[];
  testRecords: TestRecord[];
}

export interface WorkOrder {
  id: number;
  woNumber: string;
  assetCode: string;
  type: string;
  priority: string;
  status: string;
  source: string;
  station: string;
  plannedStart: string;
  plannedFinish: string;
  estHours: number;
  actualHours: number;
  openedDate: string;
  closedDate: string;
  crsBy: string;
  crsDate: string;
  shop?: string;
  defectId?: number;
  defectTitle?: string;
}

export interface MaintenanceProgram {
  id: number;
  activityCardId: number;
  title: string;
  intervalHours: number;
  intervalCycles: number;
  intervalDays: number;
  lastDoneHours: number;
  lastDoneDate: string;
  nextDueHours: number;
  nextDueDate: string;
  status: string;
  /** Visit type (PMI / PMP / OCM / OTHER) — display only, no recomputation trigger yet. */
  visitType?: string;
}

/** One engine of an aircraft (CC-02): engine 1 always, engine 2 on twin-engine types. */
export interface Engine {
  id: number;
  assetId: number;
  engineNumber: number;
  serialNumber: string;
  totalHours: number;
  totalCycles: number;
}

export interface ProgramRequest {
  assetId: number;
  activityCardId: number;
  title?: string;
  intervalHours?: number;
  intervalCycles?: number;
  intervalDays?: number;
  lastDoneHours?: number;
  lastDoneDate?: string;
  nextDueHours?: number;
  nextDueDate?: string;
}

export interface ActivityCard {
  id: number;
  taskNumber: string;
  ataChapter: string;
  title: string;
  description: string;
  reference: string;
  estManHours: number;
  source: string;
  createdDate: string;
}

export interface AdSbRecord {
  id: number;
  assetId: number;
  assetCode: string;
  partId: number;
  partSerialNumber: string;
  referenceNumber: string;
  title: string;
  type: string;
  applicability: string;
  dueDate: string;
  status: string;
}

export interface TestRecord {
  id: number;
  workOrderId: number;
  woNumber: string;
  defectId: number;
  defectTitle: string;
  testType: string;
  performedBy: string;
  testedBy: string;
  inspector: string;
  result: string;
  remarks: string;
  testDate: string;
}

export interface PartItem {
  id: number;
  partNumber: string;
  serialNumber: string;
  nomenclature: string;
  manufacturer: string;
  status: string;
  lifeLimitHours: number;
  lifeLimitCycles: number;
  lifeLimitDate: string;
  lifeLimited: boolean;
  tsnHours: number;
  csnCycles: number;
}

export interface LifeExtension {
  id: number;
  partId: number;
  partNumber: string;
  partSerialNumber: string;
  partNomenclature: string;
  previousLimitHours: number;
  previousLimitCycles: number;
  previousLimitDate: string;
  newLimitHours: number;
  newLimitCycles: number;
  newLimitDate: string;
  reason: string;
  basis: string;
  authority: string;
  authorityReference: string;
  approvedBy: string;
  approvedDate: string;
  effectiveDate: string;
  status: string;
}

export interface AssetRequest {
  code: string;
  name: string;
  type: string;
  serialNumber: string;
  registration?: string;
  status?: string;
  totalHours?: number;
  totalCycles?: number;
  nextMaintenanceDue?: string;
}

export interface WorkOrderRequest {
  woNumber: string;
  assetId: number;
  type: string;
  priority: string;
  source: string;
  station?: string;
  plannedStart?: string;
  plannedFinish?: string;
  estHours?: number;
  actualHours?: number;
}

export interface PartRequest {
  assemblyId: number;
  partNumber: string;
  serialNumber: string;
  nomenclature: string;
  manufacturer?: string;
  status?: string;
  tsnHours?: number;
  csnCycles?: number;
  tsoHours?: number;
  lifeLimitHours?: number;
  lifeLimitCycles?: number;
  lifeLimitDate?: string;
  releaseCertNumber?: string;
  installedDate?: string;
}

export interface DefectRequest {
  assetId: number;
  partId?: number;
  title: string;
  description: string;
  ataChapter: string;
  statusSymbol: string;
  status: string;
  reportedBy: string;
  flightHoursAtReport: number;
  flightCyclesAtReport: number;
  reportedDate: string;
  workOrderId?: number;
  whenDiscovered?: string;
  howRecognized?: string;
  malfunctionEffect?: number;
  systemCode?: string;
  wuc?: string;
  functionalGroupCode?: string;
  delayReason?: string;
  timeDiscovered?: string;
  corrosionFlag?: boolean;
  grounding?: boolean;
}

export interface Inspection {
  id: number;
  assetId: number;
  title: string;
  description: string;
  intervalHours: number;
  intervalDays: number;
  lastDoneDate: string;
  nextDueDate: string;
  status: string;
  referenceCode: string;
  referenceId: number;
  frequencyWeek: number;
  frequencyMonth: number;
  frequencyYear: number;
  nextDueHours: number;
  nextDueLanding: number;
  engineSerial: string;
  itemInspectionId: number;
  dueChangeAuthorization: string;
  dueChangeDate: string;
  dueChangedBy: string;
  /** Visit type (PMI / PMP / OCM / OTHER) — drives the complete-endpoint due rule. */
  visitType?: string;
  /** Parent PMP interval (hours) of a PMI item — informational only. */
  pmpIntervalHours?: number;
  /** Hours the inspection was last done at (set by the complete endpoint). */
  lastDoneHours?: number;
}

export interface InspectionRequest {
  assetId: number;
  title?: string;
  description?: string;
  intervalHours?: number;
  intervalDays?: number;
  frequencyWeek?: number;
  frequencyMonth?: number;
  frequencyYear?: number;
  lastDoneDate?: string;
  nextDueDate?: string;
  nextDueHours?: number;
  nextDueLanding?: number;
  engineSerial?: string;
  referenceCode?: string;
  itemInspectionId?: number;
  status?: string;
  visitType?: string;
  pmpIntervalHours?: number;
}

export interface InspectionUpdateRequest {
  referenceCode?: string;
  intervalHours?: number;
  intervalDays?: number;
  frequencyWeek?: number;
  frequencyMonth?: number;
  frequencyYear?: number;
  lastDoneDate?: string;
  nextDueDate?: string;
  nextDueHours?: number;
  nextDueLanding?: number;
  engineSerial?: string;
  dueChangeAuthorization?: string;
  dueChangedBy?: string;
  visitType?: string;
  pmpIntervalHours?: number;
}

/** Complete a form -18 inspection: {actualHours?, actualDate?} — both default server-side. */
export interface InspectionCompleteRequest {
  actualHours?: number;
  actualDate?: string;
}

export interface Reference {
  id: number;
  referenceCode: string;
  fileName: string;
  fileSummary: string;
  hasFile: boolean;
}

export interface InspectionItem {
  id: number;
  description: string;
  referenceCode: string;
  referenceId: number;
  frequencyHours: number;
  frequencyDays: number;
  frequencyWeek: number;
  frequencyMonth: number;
  frequencyYear: number;
}

export interface InspectionTemplate {
  id: number;
  helicopterModel: string;
  inspectionItemId: number;
  itemDescription: string;
  referenceCode: string;
  referenceId: number;
  frequencyHours: number;
  frequencyDays: number;
  frequencyWeek: number;
  frequencyMonth: number;
  frequencyYear: number;
}

export interface TemplateApplyResult {
  created: number;
  skipped: number;
}

export interface Modification {
  id: number;
  assetId: number;
  modificationNumber: string;
  title: string;
  mwoReference: string;
  complianceStatus: string;
  appliedDate: string;
}

export interface RecurringDefect {
  id: number;
  defectId: number;
  assetId: number;
  ataChapter: string;
  failureMode: string;
  occurrenceCount: number;
  flightSegmentsWindow: number;
  recurring: boolean;
  status: string;
  createdDate: string;
}

export interface FlightCrewMember {
  id: number;
  role: string;
  name: string;
}

export interface FlightRecord {
  id: number;
  assetId: number;
  assetCode: string;
  flightDate: string;
  tailNumber: string;
  serialNumber: string;
  model: string;
  organization: string;
  station: string;
  flightHours: number;
  flightMinutes: number;
  landings: number;
  autoRotations: number;
  hotStarts: number;
  engine1Serial: string;
  engine2Serial: string;
  engine1Hours: number;
  engine2Hours: number;
  status: string;
  crew: FlightCrewMember[];
}

export interface FlightCrewRequest {
  role: string;
  name: string;
}

export interface FlightRecordRequest {
  assetId: number;
  flightDate?: string;
  tailNumber?: string;
  serialNumber?: string;
  model?: string;
  organization?: string;
  station?: string;
  flightHours: number;
  flightMinutes: number;
  landings?: number;
  autoRotations?: number;
  hotStarts?: number;
  engine1Serial?: string;
  engine2Serial?: string;
  engine1Hours?: number;
  engine2Hours?: number;
  crew?: FlightCrewRequest[];
}

export interface FlightRecordUpdateRequest {
  flightDate?: string;
  tailNumber?: string;
  serialNumber?: string;
  model?: string;
  organization?: string;
  station?: string;
  flightHours: number;
  flightMinutes: number;
  landings?: number;
  autoRotations?: number;
  hotStarts?: number;
  engine1Serial?: string;
  engine2Serial?: string;
  engine1Hours?: number;
  engine2Hours?: number;
  crew?: FlightCrewRequest[];
}

/** Outcome of one due-transfer run: {created, inspections, programs}. */
export interface DueTransferResult {
  created: number;
  inspections: number;
  programs: number;
}

export interface EndDayResult {
  flightRecord: FlightRecord;
  transfer: DueTransferResult;
  totalHours: number;
  totalLandings: number;
  totalCycles: number;
}

export interface Cannibalization {
  id: number;
  cannibalizationNumber: string;
  donorAssetCode: string;
  receivingAssetCode: string;
  partNumber: string;
  partSerialNumber: string;
  partNomenclature: string;
  reason: string;
  authorizationBy: string;
  authorizedDate: string;
  status: string;
  removedDate: string;
  installedDate: string;
}

export interface CannibalizationRequest {
  donorAssetId: number;
  receivingAssetId: number;
  partId: number;
  cannibalizationNumber?: string;
  reason?: string;
  authorizationBy?: string;
  authorizedDate?: string;
  status?: string;
  removedDate?: string;
  installedDate?: string;
}

export interface CarryForward {
  id: number;
  assetCode: string;
  defectTitle: string;
  reason: string;
  carriedFromDate: string;
  statusSymbol: string;
  status: string;
  createdDate: string;
}

@Injectable({ providedIn: 'root' })
export class ApiService {
  private base = '/api';

  constructor(private http: HttpClient) { }

  getUnitItems(): Observable<UnitItem[]> {
    return this.http.get<UnitItem[]>(`${this.base}/unit-items`);
  }

  createAsset(a: Partial<AssetRequest>): Observable<UnitItem> {
    return this.http.post<UnitItem>(`${this.base}/unit-items`, a);
  }

  searchUnitItems(q: string): Observable<UnitItem[]> {
    const params = new HttpParams().set('q', q);
    return this.http.get<UnitItem[]>(`${this.base}/unit-items/search`, { params });
  }

  getUnitItem(id: number): Observable<UnitItemDetail> {
    return this.http.get<UnitItemDetail>(`${this.base}/unit-items/${id}`);
  }

  getLogbook(id: number): Observable<LogbookEntry[]> {
    return this.http.get<LogbookEntry[]>(`${this.base}/unit-items/${id}/logbook`);
  }

  getHistory(id: number): Observable<HistoryRecord[]> {
    return this.http.get<HistoryRecord[]>(`${this.base}/unit-items/${id}/history`);
  }

  getDefects(assetId?: number): Observable<Defect[]> {
    let params = new HttpParams();
    if (assetId != null) { params = params.set('assetId', String(assetId)); }
    return this.http.get<Defect[]>(`${this.base}/defects`, { params });
  }

  getDefect(id: number): Observable<DefectDetail> {
    return this.http.get<DefectDetail>(`${this.base}/defects/${id}`);
  }

  getMostSerious(assetId: number): Observable<MostSerious> {
    const params = new HttpParams().set('assetId', String(assetId));
    return this.http.get<MostSerious>(`${this.base}/defects/most-serious`, { params });
  }

  getRelatedActions(defectId: number): Observable<RelatedAction[]> {
    return this.http.get<RelatedAction[]>(`${this.base}/defects/${defectId}/related-actions`);
  }

  addRelatedAction(defectId: number, a: Partial<RelatedAction>): Observable<RelatedAction> {
    return this.http.post<RelatedAction>(`${this.base}/defects/${defectId}/related-actions`, a);
  }

  getTiFindings(defectId: number): Observable<TiFinding[]> {
    return this.http.get<TiFinding[]>(`${this.base}/defects/${defectId}/ti-findings`);
  }

  addTiFinding(defectId: number, f: Partial<TiFinding>): Observable<TiFinding> {
    return this.http.post<TiFinding>(`${this.base}/defects/${defectId}/ti-findings`, f);
  }

  getDeferrals(defectId: number): Observable<DeferredFault[]> {
    return this.http.get<DeferredFault[]>(`${this.base}/defects/${defectId}/deferrals`);
  }

  /** Phase F (CH-40): all -14-1 deferral records of one aircraft, for the print sheet. */
  getDeferredFaults(assetId: number): Observable<DeferredFault[]> {
    const params = new HttpParams().set('assetId', String(assetId));
    return this.http.get<DeferredFault[]>(`${this.base}/defects/deferred-faults`, { params });
  }

  correctDefect(id: number, c: any): Observable<Defect> {
    return this.http.post<Defect>(`${this.base}/defects/${id}/correct`, c);
  }

  deferDefect(id: number, d: any): Observable<DeferredFault> {
    return this.http.post<DeferredFault>(`${this.base}/defects/${id}/defer`, d);
  }

  /** Phase D (CH-23): TI symbol assignment — assign/change a defect's status symbol. */
  assignDefectSymbol(id: number, s: { symbol: string; tiPid: string; date?: string }): Observable<Defect> {
    return this.http.patch<Defect>(`${this.base}/defects/${id}/symbol`, s);
  }

  /** Phase D (CH-24): convert a defect into a work order (DRAFT, auto-numbered WO-XXXX). */
  createWorkOrderForDefect(id: number): Observable<WorkOrder> {
    return this.http.post<WorkOrder>(`${this.base}/defects/${id}/create-work-order`, {});
  }

  carryForwardDefect(id: number, c: any): Observable<Defect> {
    return this.http.post<Defect>(`${this.base}/defects/${id}/carry-forward`, c || {});
  }

  reEnterDeferredFault(deferredFaultId: number): Observable<Defect> {
    return this.http.post<Defect>(`${this.base}/defects/deferred-faults/${deferredFaultId}/re-enter`, {});
  }

  getRecurringDefects(): Observable<RecurringDefect[]> {
    return this.http.get<RecurringDefect[]>(`${this.base}/defects/recurring`);
  }

  getWorkOrders(assetId?: number): Observable<WorkOrder[]> {
    let params = new HttpParams();
    if (assetId != null) { params = params.set('assetId', String(assetId)); }
    return this.http.get<WorkOrder[]>(`${this.base}/work-orders`, { params });
  }

  getWorkOrderDetail(id: number): Observable<WorkOrderDetail> {
    return this.http.get<WorkOrderDetail>(`${this.base}/work-orders/${id}/detail`);
  }

  createWorkOrder(w: WorkOrderRequest): Observable<WorkOrder> {
    return this.http.post<WorkOrder>(`${this.base}/work-orders`, w);
  }

  /** Phase D (CH-24): "send to shop" — record the shop and move a DRAFT work order to OPEN. */
  sendWorkOrderToShop(id: number, shop: string): Observable<WorkOrder> {
    return this.http.post<WorkOrder>(`${this.base}/work-orders/${id}/send-to-shop`, { shop });
  }

  getPrograms(assetId: number): Observable<MaintenanceProgram[]> {
    const params = new HttpParams().set('assetId', String(assetId));
    return this.http.get<MaintenanceProgram[]>(`${this.base}/programs`, { params });
  }

  createProgram(p: Partial<ProgramRequest>): Observable<MaintenanceProgram> {
    return this.http.post<MaintenanceProgram>(`${this.base}/programs`, p);
  }

  updateProgramStatus(id: number, status: string): Observable<MaintenanceProgram> {
    return this.http.patch<MaintenanceProgram>(`${this.base}/programs/${id}/status`, { status });
  }

  getInspections(assetId: number): Observable<Inspection[]> {
    const params = new HttpParams().set('assetId', String(assetId));
    return this.http.get<Inspection[]>(`${this.base}/inspections`, { params });
  }

  /** Phase F (CH-11): complete a form -18 inspection and recompute its next due. */
  completeInspection(id: number, c: InspectionCompleteRequest): Observable<Inspection> {
    return this.http.post<Inspection>(`${this.base}/inspections/${id}/complete`, c || {});
  }

  createInspection(i: Partial<InspectionRequest>): Observable<Inspection> {
    return this.http.post<Inspection>(`${this.base}/inspections`, i);
  }

  updateInspection(id: number, i: Partial<InspectionUpdateRequest>): Observable<Inspection> {
    return this.http.put<Inspection>(`${this.base}/inspections/${id}`, i);
  }

  deleteInspection(id: number): Observable<void> {
    return this.http.delete<void>(`${this.base}/inspections/${id}`);
  }

  getReferences(): Observable<Reference[]> {
    return this.http.get<Reference[]>(`${this.base}/references`);
  }

  createReference(r: Partial<Reference>): Observable<Reference> {
    return this.http.post<Reference>(`${this.base}/references`, r);
  }

  updateReference(id: number, r: Partial<Reference>): Observable<Reference> {
    return this.http.put<Reference>(`${this.base}/references/${id}`, r);
  }

  deleteReference(id: number): Observable<void> {
    return this.http.delete<void>(`${this.base}/references/${id}`);
  }

  uploadReferenceFile(id: number, file: File): Observable<Reference> {
    const form = new FormData();
    form.append('file', file);
    return this.http.post<Reference>(`${this.base}/references/${id}/file`, form);
  }

  referenceFileUrl(id: number): string {
    return `${this.base}/references/${id}/file`;
  }

  getInspectionItems(): Observable<InspectionItem[]> {
    return this.http.get<InspectionItem[]>(`${this.base}/inspection-items`);
  }

  createInspectionItem(item: Partial<InspectionItem>): Observable<InspectionItem> {
    return this.http.post<InspectionItem>(`${this.base}/inspection-items`, item);
  }

  updateInspectionItem(id: number, item: Partial<InspectionItem>): Observable<InspectionItem> {
    return this.http.put<InspectionItem>(`${this.base}/inspection-items/${id}`, item);
  }

  deleteInspectionItem(id: number): Observable<void> {
    return this.http.delete<void>(`${this.base}/inspection-items/${id}`);
  }

  getInspectionTemplates(model?: string): Observable<InspectionTemplate[]> {
    let params = new HttpParams();
    if (model) { params = params.set('model', model); }
    return this.http.get<InspectionTemplate[]>(`${this.base}/inspection-templates`, { params });
  }

  createInspectionTemplate(t: Partial<InspectionTemplate>): Observable<InspectionTemplate> {
    return this.http.post<InspectionTemplate>(`${this.base}/inspection-templates`, t);
  }

  updateInspectionTemplate(id: number, t: Partial<InspectionTemplate>): Observable<InspectionTemplate> {
    return this.http.put<InspectionTemplate>(`${this.base}/inspection-templates/${id}`, t);
  }

  deleteInspectionTemplate(id: number): Observable<void> {
    return this.http.delete<void>(`${this.base}/inspection-templates/${id}`);
  }

  applyInspectionTemplate(id: number, assetId: number): Observable<TemplateApplyResult> {
    const params = new HttpParams().set('assetId', String(assetId));
    return this.http.post<TemplateApplyResult>(`${this.base}/inspection-templates/${id}/apply`, {}, { params });
  }

  getModifications(assetId: number): Observable<Modification[]> {
    const params = new HttpParams().set('assetId', String(assetId));
    return this.http.get<Modification[]>(`${this.base}/modifications`, { params });
  }

  getCannibalizations(assetId: number): Observable<Cannibalization[]> {
    const params = new HttpParams().set('assetId', String(assetId));
    return this.http.get<Cannibalization[]>(`${this.base}/cannibalizations`, { params });
  }

  createCannibalization(c: Partial<CannibalizationRequest>): Observable<Cannibalization> {
    return this.http.post<Cannibalization>(`${this.base}/cannibalizations`, c);
  }

  getCarryForwards(assetId: number): Observable<CarryForward[]> {
    const params = new HttpParams().set('assetId', String(assetId));
    return this.http.get<CarryForward[]>(`${this.base}/carry-forwards`, { params });
  }

  getActivityCards(): Observable<ActivityCard[]> {
    return this.http.get<ActivityCard[]>(`${this.base}/activity-cards`);
  }

  createActivityCard(card: Partial<ActivityCard>): Observable<ActivityCard> {
    return this.http.post<ActivityCard>(`${this.base}/activity-cards`, card);
  }

  updateActivityCard(id: number, card: Partial<ActivityCard>): Observable<ActivityCard> {
    return this.http.put<ActivityCard>(`${this.base}/activity-cards/${id}`, card);
  }

  getDirectives(assetId?: number): Observable<AdSbRecord[]> {
    let params = new HttpParams();
    if (assetId != null) { params = params.set('assetId', String(assetId)); }
    return this.http.get<AdSbRecord[]>(`${this.base}/directives`, { params });
  }

  createDirective(d: Partial<AdSbRecord>): Observable<AdSbRecord> {
    return this.http.post<AdSbRecord>(`${this.base}/directives`, d);
  }

  updateDirective(id: number, d: Partial<AdSbRecord>): Observable<AdSbRecord> {
    return this.http.put<AdSbRecord>(`${this.base}/directives/${id}`, d);
  }

  getTestRecords(workOrderId?: number): Observable<TestRecord[]> {
    let params = new HttpParams();
    if (workOrderId != null) { params = params.set('workOrderId', String(workOrderId)); }
    return this.http.get<TestRecord[]>(`${this.base}/test-records`, { params });
  }

  createTestRecord(t: Partial<TestRecord>): Observable<TestRecord> {
    return this.http.post<TestRecord>(`${this.base}/test-records`, t);
  }

  getLifeLimitedParts(): Observable<PartItem[]> {
    const params = new HttpParams().set('lifeLimited', 'true');
    return this.http.get<PartItem[]>(`${this.base}/parts`, { params });
  }

  getParts(assetId: number): Observable<PartItem[]> {
    const params = new HttpParams().set('assetId', String(assetId));
    return this.http.get<PartItem[]>(`${this.base}/parts`, { params });
  }

  createPart(p: Partial<PartRequest>): Observable<PartItem> {
    return this.http.post<PartItem>(`${this.base}/parts`, p);
  }

  getLifeExtensions(partId?: number, assetId?: number): Observable<LifeExtension[]> {
    let params = new HttpParams();
    if (partId != null) { params = params.set('partId', String(partId)); }
    if (assetId != null) { params = params.set('assetId', String(assetId)); }
    return this.http.get<LifeExtension[]>(`${this.base}/life-extensions`, { params });
  }

  createLifeExtension(e: Partial<LifeExtension>): Observable<LifeExtension> {
    return this.http.post<LifeExtension>(`${this.base}/life-extensions`, e);
  }

  updateLifeExtensionStatus(id: number, status: string): Observable<LifeExtension> {
    return this.http.patch<LifeExtension>(`${this.base}/life-extensions/${id}`, { status });
  }

  createDefect(d: DefectRequest): Observable<Defect> {
    return this.http.post<Defect>(`${this.base}/defects`, d);
  }

  /** Due-transfer engine (Phase B): move due -18/-16 items of one asset to form -13 as Red X defects. */
  runDueTransfer(assetId: number): Observable<DueTransferResult> {
    const params = new HttpParams().set('assetId', String(assetId));
    return this.http.post<DueTransferResult>(`${this.base}/due-transfer/run`, {}, { params });
  }

  /** Phase F (CC-02): the engines of one aircraft (engine 1 always, engine 2 on twin-engine types). */
  getEngines(assetId: number): Observable<Engine[]> {
    const params = new HttpParams().set('assetId', String(assetId));
    return this.http.get<Engine[]>(`${this.base}/engines`, { params });
  }

  getFlightRecords(assetId: number): Observable<FlightRecord[]> {
    const params = new HttpParams().set('assetId', String(assetId));
    return this.http.get<FlightRecord[]>(`${this.base}/flight-records`, { params });
  }

  createFlightRecord(r: FlightRecordRequest): Observable<FlightRecord> {
    return this.http.post<FlightRecord>(`${this.base}/flight-records`, r);
  }

  updateFlightRecord(id: number, r: FlightRecordUpdateRequest): Observable<FlightRecord> {
    return this.http.put<FlightRecord>(`${this.base}/flight-records/${id}`, r);
  }

  /** Save_EndDay: transfer the day to form -13 and close the record. */
  endDayFlightRecord(id: number): Observable<EndDayResult> {
    return this.http.post<EndDayResult>(`${this.base}/flight-records/${id}/end-day`, {});
  }
}
