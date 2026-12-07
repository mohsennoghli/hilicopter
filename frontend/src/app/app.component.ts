import { Component } from '@angular/core';

/**
 * App shell: black top bar with the brand only. The aircraft selector was
 * removed — the Unit Item list is the place where a helicopter is picked,
 * so a second selector in the top bar was a duplicate.
 */
@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent {
  title = 'Helicopter Maintenance';
}
