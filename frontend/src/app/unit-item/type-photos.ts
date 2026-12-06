/** Iranian helicopter fleet: the 14 types in service (Army Aviation and Navy).
 *  Photos are Iranian helicopters from Wikimedia Commons (see README credits). */
export const IRANIAN_HELICOPTER_TYPES: string[] = [
  'Bell 214A', 'AH-1J', 'CH-47C', 'AB-206', 'Bell 212', 'AB-205',
  'Mi-17', 'Mi-171', 'Shahed 285', 'Shahed 278', 'SH-3D', 'RH-53D',
  'Mi-24', 'Mi-28NE'
];

/** One photo per helicopter type. Mi-171 reuses the Mi-17 photo, RH-53D the
 *  SH-3D photo and Mi-28NE the Mi-24 photo: no usable Commons photo of an
 *  Iranian airframe of those three types exists (see README). */
const TYPE_PHOTOS: { [type: string]: string } = {
  'Bell 214A': 'assets/images/bell-214a.jpg',
  'AH-1J': 'assets/images/ah-1j.jpg',
  'CH-47C': 'assets/images/ch-47c.jpg',
  'AB-206': 'assets/images/ab-206.jpg',
  'Bell 212': 'assets/images/bell-212.jpg',
  'AB-205': 'assets/images/ab-205.jpg',
  'Mi-17': 'assets/images/mi-17.jpg',
  'Mi-171': 'assets/images/mi-171.jpg',
  'Shahed 285': 'assets/images/shahed-285.jpg',
  'Shahed 278': 'assets/images/shahed-278.jpg',
  'SH-3D': 'assets/images/sh-3d.jpg',
  'RH-53D': 'assets/images/rh-53d.jpg',
  'Mi-24': 'assets/images/mi-24.jpg',
  'Mi-28NE': 'assets/images/mi-28ne.jpg'
};

/** Photo for the asset type; unknown types fall back to the Bell 214A photo. */
export function photoForType(type: string): string {
  return TYPE_PHOTOS[type] || 'assets/images/bell-214a.jpg';
}
