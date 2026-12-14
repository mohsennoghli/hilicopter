import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ReportDetail, ReportSummary } from '../model/report.model';

/**
 * Reports service: the single summary endpoint behind the Reports page.
 */
@Injectable({ providedIn: 'root' })
export class ReportService {
  private base = '/api';

  constructor(private http: HttpClient) { }

  getSummary(): Observable<ReportSummary> {
    return this.http.get<ReportSummary>(`${this.base}/reports/summary`);
  }

  /** Drill-down: the records that make up one clicked chart number. */
  getDetail(chart: string, label: string, q?: string): Observable<ReportDetail> {
    const params: { [key: string]: string } = { chart, label };
    if (q && q.trim()) { params.q = q.trim(); }
    return this.http.get<ReportDetail>(`${this.base}/reports/details`, { params });
  }
}
