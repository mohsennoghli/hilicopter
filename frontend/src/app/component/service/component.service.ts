import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Cannibalization, CannibalizationRequest, CarryForward, LifeExtension, PartItem, PartRequest } from '../model/component.model';

/**
 * Component service: backend calls for parts, cannibalizations and life extensions.
 */
@Injectable({ providedIn: 'root' })
export class ComponentService {
  private base = '/api';

  constructor(private http: HttpClient) { }

  getCannibalizations(assetId: number): Observable<Cannibalization[]> {
    const params = new HttpParams().set('assetId', String(assetId));
    return this.http.get<Cannibalization[]>(`${this.base}/cannibalizations`, { params });
  }

  createCannibalization(c: Partial<CannibalizationRequest>): Observable<Cannibalization> {
    return this.http.post<Cannibalization>(`${this.base}/cannibalizations`, c);
  }

  updateCannibalizationStatus(id: number, status: string): Observable<Cannibalization> {
    return this.http.patch<Cannibalization>(`${this.base}/cannibalizations/${id}/status`, { status });
  }

  getCarryForwards(assetId: number): Observable<CarryForward[]> {
    const params = new HttpParams().set('assetId', String(assetId));
    return this.http.get<CarryForward[]>(`${this.base}/carry-forwards`, { params });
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
}
