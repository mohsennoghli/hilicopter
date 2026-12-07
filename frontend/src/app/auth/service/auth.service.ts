import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { tap } from 'rxjs/operators';
import { ChangePasswordRequest, CurrentUser, LoginRequest, LoginResponse } from '../model/auth.model';

/**
 * Auth service: login/logout and the stored JWT.
 *
 * The token and the logged-in user's identity are kept in localStorage so a
 * page refresh keeps the session (the token itself is valid for 8 hours —
 * see app.jwt.expiration-ms on the backend). Logging out clears both and
 * sends the user back to /login. There is no refresh flow in milestone 2:
 * when the token expires the API answers 401 and the interceptor routes
 * the user to /login.
 */
@Injectable({ providedIn: 'root' })
export class AuthService {
  private base = '/api/auth';
  private tokenKey = 'heli-auth-token';
  private userKey = 'heli-auth-user';

  constructor(private http: HttpClient) { }

  login(request: LoginRequest): Observable<LoginResponse> {
    return this.http.post<LoginResponse>(`${this.base}/login`, request).pipe(
      tap(response => {
        localStorage.setItem(this.tokenKey, response.token);
        const user: CurrentUser = { username: response.username, fullName: response.fullName, role: response.role };
        localStorage.setItem(this.userKey, JSON.stringify(user));
      })
    );
  }

  /** Clears the session. The caller navigates to /login. */
  logout(): void {
    localStorage.removeItem(this.tokenKey);
    localStorage.removeItem(this.userKey);
  }

  getToken(): string | null {
    return localStorage.getItem(this.tokenKey);
  }

  isLoggedIn(): boolean {
    return this.getToken() !== null;
  }

  getCurrentUser(): CurrentUser | null {
    const raw = localStorage.getItem(this.userKey);
    if (!raw) {
      return null;
    }
    try {
      return JSON.parse(raw) as CurrentUser;
    } catch {
      return null;
    }
  }

  changePassword(request: ChangePasswordRequest): Observable<void> {
    return this.http.post<void>(`${this.base}/change-password`, request);
  }
}
