/**
 * Flight-record (form 12-2408) and due-transfer models.
 */
export interface FlightCrewMember {
  id: number;
  role: string;
  name: string;
}

export interface FlightRecord {
  id: number;
  assetId: number;
  assetCode: string;
  flightDate: string;
  tailNumber: string;
  serialNumber: string;
  model: string;
  organization: string;
  station: string;
  flightHours: number;
  flightMinutes: number;
  landings: number;
  autoRotations: number;
  hotStarts: number;
  engine1Serial: string;
  engine2Serial: string;
  engine1Hours: number;
  engine2Hours: number;
  status: string;
  crew: FlightCrewMember[];
}

export interface FlightCrewRequest {
  role: string;
  name: string;
}

export interface FlightRecordRequest {
  assetId: number;
  flightDate?: string;
  tailNumber?: string;
  serialNumber?: string;
  model?: string;
  organization?: string;
  station?: string;
  flightHours: number;
  flightMinutes: number;
  landings?: number;
  autoRotations?: number;
  hotStarts?: number;
  engine1Serial?: string;
  engine2Serial?: string;
  engine1Hours?: number;
  engine2Hours?: number;
  crew?: FlightCrewRequest[];
}

export interface FlightRecordUpdateRequest {
  flightDate?: string;
  tailNumber?: string;
  serialNumber?: string;
  model?: string;
  organization?: string;
  station?: string;
  flightHours: number;
  flightMinutes: number;
  landings?: number;
  autoRotations?: number;
  hotStarts?: number;
  engine1Serial?: string;
  engine2Serial?: string;
  engine1Hours?: number;
  engine2Hours?: number;
  crew?: FlightCrewRequest[];
}

/** Outcome of one due-transfer run: {created, inspections, programs}. */

export interface DueTransferResult {
  created: number;
  inspections: number;
  programs: number;
  /** DRAFT work orders generated from the due -16 programs in this run (Wave 3) — one per program. */
  workOrders: number;
}

export interface EndDayResult {
  flightRecord: FlightRecord;
  transfer: DueTransferResult;
  totalHours: number;
  totalLandings: number;
  totalCycles: number;
}
