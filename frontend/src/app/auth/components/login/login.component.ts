import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { AuthService } from '../../service/auth.service';

/**
 * Login page (public route /login). On success the user is sent to the
 * page they originally wanted (returnUrl) or to the Unit Item list.
 * A wrong username/password shows "Invalid username or password." — the
 * same message the backend returns, without saying which part was wrong.
 */
@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent implements OnInit {
  username = '';
  password = '';
  loading = false;
  error = '';

  constructor(
    private auth: AuthService,
    private router: Router,
    private route: ActivatedRoute
  ) { }

  ngOnInit(): void {
    if (this.auth.isLoggedIn()) {
      this.router.navigate(['/']);
    }
  }

  login(): void {
    if (!this.username || !this.password) {
      this.error = 'Enter your username and password.';
      return;
    }
    this.loading = true;
    this.error = '';
    this.auth.login({ username: this.username, password: this.password }).subscribe(
      () => {
        this.loading = false;
        const returnUrl = this.route.snapshot.queryParamMap.get('returnUrl') || '/';
        this.router.navigateByUrl(returnUrl);
      },
      err => {
        this.loading = false;
        this.error = err && err.status === 401
          ? 'Invalid username or password.'
          : 'Login failed. Check that the backend is running and try again.';
      }
    );
  }
}
