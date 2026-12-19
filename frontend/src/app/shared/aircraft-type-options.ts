import { AircraftType } from '../component/model/component.model';

/**
 * Aircraft-type choices for every form that picks a type (new
 * helicopter, activity card, inspection template). The choices come
 * from the central registry (GET /api/aircraft-types): the option
 * value is the type name, the label shows the name and its 10-digit
 * Modreska code, so a type defined in the «Aircraft Types & Parts
 * Bank» form appears in every dropdown at once. The built-in list of
 * the 14 fleet types is only the fallback while the registry cannot
 * be loaded, so the forms never break.
 */
export interface AircraftTypeOption {
  name: string;
  /** Modreska code; empty for a fallback option. */
  code: string;
}

/** The 14 Iranian fleet types, used only as the offline fallback. */
export const FALLBACK_AIRCRAFT_TYPE_NAMES: string[] = [
  'Bell 214A', 'AH-1J', 'CH-47C', 'AB-206', 'Bell 212', 'AB-205',
  'Mi-17', 'Mi-171', 'Shahed 285', 'Shahed 278', 'SH-3D', 'RH-53D',
  'Mi-24', 'Mi-28NE'
];

export function fallbackAircraftTypeOptions(): AircraftTypeOption[] {
  return FALLBACK_AIRCRAFT_TYPE_NAMES.map(name => ({ name, code: '' }));
}

export function aircraftTypeOptions(types: AircraftType[]): AircraftTypeOption[] {
  return (types || []).map(t => ({ name: t.name, code: t.code || '' }));
}

/** Dropdown label: type name plus Modreska code when known. */
export function aircraftTypeLabel(option: AircraftTypeOption): string {
  return option.code ? option.name + ' — ' + option.code : option.name;
}
