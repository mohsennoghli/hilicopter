import { Component, OnInit } from '@angular/core';
import { LanguageService } from './shared/i18n/language.service';

/**
 * App shell: black top bar with the brand and the language switch.
 * The aircraft selector was removed — the Unit Item list is the place
 * where a helicopter is picked, so a second selector in the top bar
 * was a duplicate.
 */
@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent implements OnInit {
  title = 'Helicopter Maintenance';

  constructor(public language: LanguageService) { }

  ngOnInit(): void {
    this.language.init();
  }

  toggleLanguage(): void {
    this.language.toggle();
  }
}
