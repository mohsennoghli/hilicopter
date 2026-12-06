/**
 * Reports: one KPI / chart dataset from GET /api/reports/summary.
 * Every number is computed live from the existing tables; nothing here
 * is stored.
 */
export interface ReportCount {
  label: string;
  count: number;
}

export interface ReportSummary {
  totalAssets: number;
  readyAssets: number;
  groundedAssets: number;
  inMaintenanceAssets: number;
  retiredAssets: number;
  openDefects: number;
  dueInspections: number;
  openWorkOrders: number;
  fleetByStatus: ReportCount[];
  fleetByType: ReportCount[];
  defectsByStatus: ReportCount[];
  defectsBySymbol: ReportCount[];
  topFaultSystems: ReportCount[];
  workOrdersByStatus: ReportCount[];
  inspectionsDueSoon: number;
  inspectionsDue: number;
  inspectionsOverdue: number;
  programsDueSoon: number;
  programsOverdue: number;
}
