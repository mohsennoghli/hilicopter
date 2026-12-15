import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ActivityCard, AdSbRecord, ExplodedViewFigure, Inspection, InspectionCompleteRequest, InspectionItem, InspectionRequest, InspectionTemplate, InspectionUpdateRequest, MaintenanceProgram, Modification, ProgramRequest, Reference, StandardFailure, TemplateApplyResult } from '../model/program.model';

/**
 * Program service: backend calls for programs, inspections and directives.
 */
@Injectable({ providedIn: 'root' })
export class ProgramService {
  private base = '/api';

  constructor(private http: HttpClient) { }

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

  /** Every inspection in the fleet (for scoped KPI counts). */
  getAllInspections(): Observable<Inspection[]> {
    return this.http.get<Inspection[]>(`${this.base}/inspections`);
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

  getReference(id: number): Observable<Reference> {
    return this.http.get<Reference>(`${this.base}/references/${id}`);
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

  /** Raw stored bytes, for the in-app file viewer (magic-byte checked there). */
  downloadReferenceFile(id: number): Observable<Blob> {
    return this.http.get(`${this.base}/references/${id}/file`, { responseType: 'blob' });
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

  getStandardFailures(type?: string): Observable<StandardFailure[]> {
    let params = new HttpParams();
    if (type) { params = params.set('type', type); }
    return this.http.get<StandardFailure[]>(`${this.base}/standard-failures`, { params });
  }

  getStandardFailure(id: number): Observable<StandardFailure> {
    return this.http.get<StandardFailure>(`${this.base}/standard-failures/${id}`);
  }

  getExplodedViewFigures(type?: string): Observable<ExplodedViewFigure[]> {
    let params = new HttpParams();
    if (type) { params = params.set('type', type); }
    return this.http.get<ExplodedViewFigure[]>(`${this.base}/exploded-view-figures`, { params });
  }

  getExplodedViewFigure(id: number): Observable<ExplodedViewFigure> {
    return this.http.get<ExplodedViewFigure>(`${this.base}/exploded-view-figures/${id}`);
  }
}
