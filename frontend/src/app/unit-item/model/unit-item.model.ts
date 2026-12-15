/**
 * Unit-item (helicopter / asset) models.
 */
export interface UnitItem {
  id: number;
  code: string;
  name: string;
  type: string;
  serialNumber: string;
  registration: string;
  location: string;
  status: string;
  totalHours: number;
  totalCycles: number;
  nextMaintenanceDue: string;
  openDefects: number;
}

export interface Assembly {
  id: number;
  name: string;
  assemblyType: string;
  position: string;
  code: string;
  children: Assembly[];
}

export interface UnitItemDetail extends UnitItem {
  assemblies: Assembly[];
}

export interface LogbookEntry {
  id: number;
  entryDate: string;
  entryType: string;
  description: string;
  flightHours: number;
  flightCycles: number;
  crsReference: string;
  createdBy: string;
}

export interface HistoryRecord {
  id: number;
  recordType: string;
  eventDate: string;
  description: string;
  hoursAtEvent: number;
  cyclesAtEvent: number;
  reference: string;
}

/** One engine of an aircraft (CC-02): engine 1 always, engine 2 on twin-engine types. */

export interface Engine {
  id: number;
  assetId: number;
  engineNumber: number;
  serialNumber: string;
  totalHours: number;
  totalCycles: number;
}

/** Edit of a helicopter's identity data; code, type and totals stay fixed. */
export interface AssetUpdateRequest {
  name: string;
  serialNumber: string;
  registration?: string | null;
  location?: string | null;
  status?: string;
}

export interface AssetRequest {
  code: string;
  name: string;
  type: string;
  serialNumber: string;
  registration?: string;
  location?: string;
  status?: string;
  totalHours?: number;
  totalCycles?: number;
  nextMaintenanceDue?: string;
}

/** One failed row of an Excel unit-item import (Excel row number + reason). */
export interface UnitItemImportError {
  rowNumber: number;
  reason: string;
}

/** Result of an Excel unit-item import: rows read, rows created, per-row errors. */
export interface UnitItemImportResult {
  totalRows: number;
  importedCount: number;
  errors: UnitItemImportError[];
}
