import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from './auth/service/auth.service';

/**
 * App shell: black top bar with the brand only. The aircraft selector was
 * removed — the Unit Item list is the place where a helicopter is picked,
 * so a second selector in the top bar was a duplicate.
 *
 * Milestone 2 auth: the header (brand + section links) is hidden on the
 * /login page, and the top bar shows the logged-in user with a Log out
 * button. Logging out clears the token and sends the user to /login.
 */
@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent {
  title = 'Helicopter Maintenance';

  constructor(public router: Router, public auth: AuthService) { }

  logout(): void {
    this.auth.logout();
    this.router.navigate(['/login']);
  }
}
