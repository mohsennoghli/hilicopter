import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ReportSummary } from '../model/report.model';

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
}
