/**
 * Defect (form -13) models.
 */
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
