import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AircraftType, AssemblyRequest, Cannibalization, CannibalizationRequest, CarryForward, LifeExtension, PartCatalogItem, PartItem, PartRequest } from '../model/component.model';
import { Assembly } from '../../unit-item/model/unit-item.model';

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

  updatePart(id: number, p: Partial<PartRequest>): Observable<PartItem> {
    return this.http.put<PartItem>(`${this.base}/parts/${id}`, p);
  }

  deletePart(id: number): Observable<void> {
    return this.http.delete<void>(`${this.base}/parts/${id}`);
  }

  createAssembly(a: Partial<AssemblyRequest>): Observable<Assembly> {
    return this.http.post<Assembly>(`${this.base}/assemblies`, a);
  }

  updateAssembly(id: number, a: Partial<AssemblyRequest>): Observable<Assembly> {
    return this.http.put<Assembly>(`${this.base}/assemblies/${id}`, a);
  }

  deleteAssembly(id: number): Observable<void> {
    return this.http.delete<void>(`${this.base}/assemblies/${id}`);
  }

  getLifeExtensions(partId?: number, assetId?: number): Observable<LifeExtension[]> {
    let params = new HttpParams();
    if (partId != null) { params = params.set('partId', String(partId)); }
    if (assetId != null) { params = params.set('assetId', String(assetId)); }
    return this.http.get<LifeExtension[]>(`${this.base}/life-extensions`, { params });
  }

  getAircraftTypes(): Observable<AircraftType[]> {
    return this.http.get<AircraftType[]>(`${this.base}/aircraft-types`);
  }

  createAircraftType(t: Partial<AircraftType>): Observable<AircraftType> {
    return this.http.post<AircraftType>(`${this.base}/aircraft-types`, t);
  }

  updateAircraftType(id: number, t: Partial<AircraftType>): Observable<AircraftType> {
    return this.http.put<AircraftType>(`${this.base}/aircraft-types/${id}`, t);
  }

  deleteAircraftType(id: number): Observable<void> {
    return this.http.delete<void>(`${this.base}/aircraft-types/${id}`);
  }

  getPartCatalog(typeCode?: string, typeName?: string): Observable<PartCatalogItem[]> {
    let params = new HttpParams();
    if (typeCode) { params = params.set('typeCode', typeCode); }
    if (typeName) { params = params.set('typeName', typeName); }
    return this.http.get<PartCatalogItem[]>(`${this.base}/part-catalog`, { params });
  }

  createPartCatalogItem(i: Partial<PartCatalogItem>): Observable<PartCatalogItem> {
    return this.http.post<PartCatalogItem>(`${this.base}/part-catalog`, i);
  }

  updatePartCatalogItem(id: number, i: Partial<PartCatalogItem>): Observable<PartCatalogItem> {
    return this.http.put<PartCatalogItem>(`${this.base}/part-catalog/${id}`, i);
  }

  deletePartCatalogItem(id: number): Observable<void> {
    return this.http.delete<void>(`${this.base}/part-catalog/${id}`);
  }

  createLifeExtension(e: Partial<LifeExtension>): Observable<LifeExtension> {
    return this.http.post<LifeExtension>(`${this.base}/life-extensions`, e);
  }

  updateLifeExtensionStatus(id: number, status: string): Observable<LifeExtension> {
    return this.http.patch<LifeExtension>(`${this.base}/life-extensions/${id}`, { status });
  }
}
