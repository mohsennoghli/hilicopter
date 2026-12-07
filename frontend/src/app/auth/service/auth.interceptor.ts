import { Injectable } from '@angular/core';
import { HttpErrorResponse, HttpEvent, HttpHandler, HttpInterceptor, HttpRequest } from '@angular/common/http';
import { Router } from '@angular/router';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { AuthService } from './auth.service';

/**
 * Attaches the stored JWT as "Authorization: Bearer <token>" to every /api
 * call, and routes the user to /login when the API answers 401 (token
 * missing, expired or invalid). The login call itself is exempt from the
 * redirect — a wrong password must show its error on the login page,
 * not reload it.
 */
@Injectable()
export class AuthInterceptor implements HttpInterceptor {

  constructor(private auth: AuthService, private router: Router) { }

  intercept(req: HttpRequest<unknown>, next: HttpHandler): Observable<HttpEvent<unknown>> {
    const token = this.auth.getToken();
    const authed = token && req.url.startsWith('/api')
      ? req.clone({ setHeaders: { Authorization: `Bearer ${token}` } })
      : req;
    return next.handle(authed).pipe(
      catchError((error: unknown) => {
        if (error instanceof HttpErrorResponse && error.status === 401
            && !req.url.includes('/api/auth/login')
            && this.router.url !== '/login') {
          this.auth.logout();
          this.router.navigate(['/login']);
        }
        return throwError(error);
      })
    );
  }
}
