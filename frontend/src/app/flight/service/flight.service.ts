import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { DueTransferResult, EndDayResult, FlightRecord, FlightRecordRequest, FlightRecordUpdateRequest } from '../model/flight.model';

/**
 * Flight service: backend calls for flight records.
 */
@Injectable({ providedIn: 'root' })
export class FlightService {
  private base = '/api';

  constructor(private http: HttpClient) { }

/** Due-transfer engine (Phase B): move due -18/-16 items of one asset to form -13 as Red X defects. */

  runDueTransfer(assetId: number): Observable<DueTransferResult> {
    const params = new HttpParams().set('assetId', String(assetId));
    return this.http.post<DueTransferResult>(`${this.base}/due-transfer/run`, {}, { params });
  }

  getFlightRecords(assetId: number): Observable<FlightRecord[]> {
    const params = new HttpParams().set('assetId', String(assetId));
    return this.http.get<FlightRecord[]>(`${this.base}/flight-records`, { params });
  }

  createFlightRecord(r: FlightRecordRequest): Observable<FlightRecord> {
    return this.http.post<FlightRecord>(`${this.base}/flight-records`, r);
  }

  updateFlightRecord(id: number, r: FlightRecordUpdateRequest): Observable<FlightRecord> {
    return this.http.put<FlightRecord>(`${this.base}/flight-records/${id}`, r);
  }

/** Save_EndDay: transfer the day to form -13 and close the record. */

  endDayFlightRecord(id: number): Observable<EndDayResult> {
    return this.http.post<EndDayResult>(`${this.base}/flight-records/${id}/end-day`, {});
  }
}
