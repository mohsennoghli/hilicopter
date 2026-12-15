import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AssetRequest, AssetUpdateRequest, Engine, HistoryRecord, LogbookEntry, UnitItem, UnitItemDetail, UnitItemImportResult } from '../model/unit-item.model';

/**
 * UnitItem service: backend calls for unit items.
 */
@Injectable({ providedIn: 'root' })
export class UnitItemService {
  private base = '/api';

  constructor(private http: HttpClient) { }

  getUnitItems(): Observable<UnitItem[]> {
    return this.http.get<UnitItem[]>(`${this.base}/unit-items`);
  }

  createAsset(a: Partial<AssetRequest>): Observable<UnitItem> {
    return this.http.post<UnitItem>(`${this.base}/unit-items`, a);
  }

  updateAsset(id: number, a: AssetUpdateRequest): Observable<UnitItem> {
    return this.http.put<UnitItem>(`${this.base}/unit-items/${id}`, a);
  }

  /** Import unit items from an .xlsx file; returns imported count + per-row errors. */
  importUnitItems(file: File): Observable<UnitItemImportResult> {
    const form = new FormData();
    form.append('file', file);
    return this.http.post<UnitItemImportResult>(`${this.base}/unit-items/import`, form);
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

/** Phase F (CC-02): the engines of one aircraft (engine 1 always, engine 2 on twin-engine types). */

  getEngines(assetId: number): Observable<Engine[]> {
    const params = new HttpParams().set('assetId', String(assetId));
    return this.http.get<Engine[]>(`${this.base}/engines`, { params });
  }
}
