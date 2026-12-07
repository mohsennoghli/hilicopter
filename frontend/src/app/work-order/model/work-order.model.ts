/**
 * Work-order (form 2408) and test-record models.
 */
import { Defect } from '../../defect/model/defect.model';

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
  /** -16 program this order was generated from (V21), if any. */
  programId?: number;
  programTitle?: string;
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

export interface WorkOrderTaskLineRequest {
  activityCardId?: number;
  sequence: number;
  taskNumber?: string;
  ataChapter?: string;
  description?: string;
  reference?: string;
  estManHours?: number;
  status?: string;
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
