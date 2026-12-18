import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Defect, DefectDetail, DefectRequest, DefectSymbolHistory, DeferredFault, Form13Record, MostSerious, RecurringDefect, RelatedAction, TiFinding } from '../model/defect.model';
import { WorkOrder } from '../../work-order/model/work-order.model';

/**
 * Defect service: backend calls for defects.
 */
@Injectable({ providedIn: 'root' })
export class DefectService {
  private base = '/api';

  constructor(private http: HttpClient) { }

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

  /** Form 13 stage 1: symbol-change timeline of one defect, oldest first. */
  getSymbolHistory(defectId: number): Observable<DefectSymbolHistory[]> {
    return this.http.get<DefectSymbolHistory[]>(`${this.base}/defects/${defectId}/symbol-history`);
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

  createDefect(d: DefectRequest): Observable<Defect> {
    return this.http.post<Defect>(`${this.base}/defects`, d);
  }

  /** Form -13 records: all OPEN -13 records of an asset, newest first (empty when none is open). */
  getForm13ByAsset(assetId: number): Observable<Form13Record[]> {
    const params = new HttpParams().set('assetId', String(assetId));
    return this.http.get<Form13Record[]>(`${this.base}/form-13`, { params });
  }

  /** All Form -13 records (global grid): optional status filter (OPEN/CLOSED); no filter = all, newest first. */
  listForm13(status?: string): Observable<Form13Record[]> {
    let params = new HttpParams();
    if (status) { params = params.set('status', status); }
    return this.http.get<Form13Record[]>(`${this.base}/form-13`, { params });
  }

  getForm13(id: number): Observable<Form13Record> {
    return this.http.get<Form13Record>(`${this.base}/form-13/${id}`);
  }

  createForm13(assetId: number): Observable<Form13Record> {
    return this.http.post<Form13Record>(`${this.base}/form-13`, { assetId });
  }

  addDefects(form13Id: number, requests: DefectRequest[]): Observable<Defect[]> {
    return this.http.post<Defect[]>(`${this.base}/form-13/${form13Id}/defects`, requests);
  }

  /** Close a Form -13 (only when every defect on it is dispositioned); returns the closed record. */
  closeForm13(id: number): Observable<Form13Record> {
    return this.http.post<Form13Record>(`${this.base}/form-13/${id}/close`, {});
  }
}
