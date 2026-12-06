/**
 * Form help: the admin-written help text shown by the Help button on each
 * main page. One row per form code; a form with no row yet has no help.
 */
export interface FormHelp {
  formCode: string;
  title: string | null;
  body: string | null;
  updatedAt: string | null;
  updatedBy: string | null;
}

export interface FormHelpRequest {
  title: string;
  body: string;
  updatedBy?: string;
}

/**
 * All form codes with a short English label each. Single source of truth
 * for the admin page (there is no backend codes endpoint).
 */
export const FORM_CODES: { code: string; label: string }[] = [
  { code: 'UNIT_ITEM', label: 'Unit Items' },
  { code: 'DEFECT', label: 'Defects' },
  { code: 'WORK_ORDER', label: 'Work Orders' },
  { code: 'FORM_12', label: 'Form 12-2408 — Flight Record' },
  { code: 'FORM_13', label: 'Form 13-2408 — Aircraft Status Record' },
  { code: 'FORM_14', label: 'Form 14-2408 — Uncorrected Fault Record' },
  { code: 'FORM_16', label: 'Form 16-2408 — Maintenance Program' },
  { code: 'FORM_18', label: 'Form 18-2408 — Special Inspection' },
  { code: 'FORM_5', label: 'Form 5-2408 — Equipment Modification Record' },
  { code: 'REFERENCES', label: 'References' },
  { code: 'INSPECTION_ITEMS', label: 'Inspection Items' },
  { code: 'INSPECTION_TEMPLATES', label: 'Inspection Templates' },
  { code: 'ACTIVITY_CARDS', label: 'Activity Cards' },
  { code: 'DIRECTIVES', label: 'Directives' },
  { code: 'PRINT_FORMS', label: 'Print Forms' },
  { code: 'CANNIBALIZATION', label: 'Cannibalization' },
  { code: 'CARRY_FORWARD', label: 'Carry Forward' },
  { code: 'TEST_RECORDS', label: 'Test Records' },
  { code: 'LIFE_EXTENSIONS', label: 'Life Extensions' },
  { code: 'STANDARD_FAILURES', label: 'Standard Failures' },
  { code: 'EXPLODED_VIEW_FIGURES', label: 'Exploded-View Figures' },
  { code: 'REPORTS', label: 'Reports' }
];
