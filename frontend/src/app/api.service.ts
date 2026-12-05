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
  estHours: number;
  actualHours: number;
}

export interface MaintenanceProgram {
  id: number;
  title: string;
  intervalHours: number;
  nextDueHours: number;
  nextDueDate: string;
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

  getDefects(): Observable<Defect[]> {
    return this.http.get<Defect[]>(`${this.base}/defects`);
  }

  getRecurringDefects(): Observable<RecurringDefect[]> {
    return this.http.get<RecurringDefect[]>(`${this.base}/defects/recurring`);
  }

  getWorkOrders(): Observable<WorkOrder[]> {
    return this.http.get<WorkOrder[]>(`${this.base}/work-orders`);
  }

  getPrograms(assetId: number): Observable<MaintenanceProgram[]> {
    const params = new HttpParams().set('assetId', String(assetId));
    return this.http.get<MaintenanceProgram[]>(`${this.base}/programs`, { params });
  }

  getInspections(assetId: number): Observable<Inspection[]> {
    const params = new HttpParams().set('assetId', String(assetId));
    return this.http.get<Inspection[]>(`${this.base}/inspections`, { params });
  }

  getModifications(assetId: number): Observable<Modification[]> {
    const params = new HttpParams().set('assetId', String(assetId));
    return this.http.get<Modification[]>(`${this.base}/modifications`, { params });
  }

  getCannibalizations(assetId: number): Observable<Cannibalization[]> {
    const params = new HttpParams().set('assetId', String(assetId));
    return this.http.get<Cannibalization[]>(`${this.base}/cannibalizations`, { params });
  }

  getCarryForwards(assetId: number): Observable<CarryForward[]> {
    const params = new HttpParams().set('assetId', String(assetId));
    return this.http.get<CarryForward[]>(`${this.base}/carry-forwards`, { params });
  }
}
