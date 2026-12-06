import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { FormHelp, FormHelpRequest } from '../model/help.model';

/**
 * Form-help service: backend calls for the admin-written help texts.
 */
@Injectable({ providedIn: 'root' })
export class HelpService {
  private base = '/api';

  constructor(private http: HttpClient) { }

  getAll(): Observable<FormHelp[]> {
    return this.http.get<FormHelp[]>(`${this.base}/form-helps`);
  }

  getByCode(formCode: string): Observable<FormHelp> {
    return this.http.get<FormHelp>(`${this.base}/form-helps/${formCode}`);
  }

  save(formCode: string, request: FormHelpRequest): Observable<FormHelp> {
    return this.http.put<FormHelp>(`${this.base}/form-helps/${formCode}`, request);
  }
}
