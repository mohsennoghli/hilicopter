import { Component, Input } from '@angular/core';

/**
 * Shared icon set: one inline-SVG system for the whole app. Every icon is
 * a 24x24 viewBox, stroke currentColor, 2px stroke, round caps/joins, so
 * each icon follows the surrounding text colour and size (the svg is
 * 1.15em, so it scales with its context). The helicopter mark uses the
 * same stroke system, not a picture. Add a case here (and a use) rather
 * than pasting a one-off SVG into a template.
 */
@Component({
  selector: 'app-icon',
  templateUrl: './app-icon.component.html',
  styleUrls: ['./app-icon.component.css']
})
export class AppIconComponent {
  /** Icon name — see the ngSwitch cases in the template. */
  @Input() name = '';
}
