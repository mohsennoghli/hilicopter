/**
 * Program (-16), inspection (-18), reference, item, template,
 * activity-card, directive and modification models.
 */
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
  aircraftType: string;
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
  sourceUrl?: string;
  kind?: string;
  coveredTypes?: string;
}

/**
 * Standard failure mode (TM research seed): investigation-reported
 * recurring mode, NOT a statistical rate (statisticalRate is false).
 */
export interface StandardFailure {
  id: number;
  code: string;
  title: string;
  systemArea: string;
  ataChapter: string;
  applicableTypes: string;
  basis: string;
  description: string;
  sourceKind: string;
  sourceName: string;
  sourceUrl: string;
  statisticalRate: boolean;
}

/** Exploded-view figure index entry (TM 55-1520-236-23P-1 figure list). */
export interface ExplodedViewFigure {
  id: number;
  figureNo: string;
  title: string;
  functionalGroup: string;
  manualPage: string;
  documentCode: string;
  sourceDoc: string;
  sourceType: string;
  applicableTypes: string;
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
