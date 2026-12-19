/**
 * Part, life-extension, cannibalization and carry-forward models.
 */
export interface PartItem {
  id: number;
  partNumber: string;
  serialNumber: string;
  nomenclature: string;
  manufacturer: string;
  status: string;
  lifeLimitHours: number;
  lifeLimitCycles: number;
  lifeLimitDate: string;
  lifeLimited: boolean;
  tsnHours: number;
  csnCycles: number;
  /** Assembly the part is installed on, if any (name and position). */
  assemblyName?: string;
  assemblyPosition?: string;
  /** Aircraft the part is installed on (via its assembly); null in store. */
  assetId?: number;
  /** Assembly the part is installed on; null in store. Prefills the edit form. */
  assemblyId?: number;
  tsoHours?: number;
  releaseCertNumber?: string;
  installedDate?: string;
}

export interface AssemblyRequest {
  assetId: number;
  parentAssemblyId?: number;
  name: string;
  assemblyType?: string;
  position?: string;
  code: string;
}

export interface LifeExtension {
  id: number;
  partId: number;
  partNumber: string;
  partSerialNumber: string;
  partNomenclature: string;
  previousLimitHours: number;
  previousLimitCycles: number;
  previousLimitDate: string;
  newLimitHours: number;
  newLimitCycles: number;
  newLimitDate: string;
  reason: string;
  basis: string;
  authority: string;
  authorityReference: string;
  approvedBy: string;
  approvedDate: string;
  effectiveDate: string;
  status: string;
}

export interface PartRequest {
  assemblyId: number;
  partNumber: string;
  serialNumber: string;
  nomenclature: string;
  manufacturer?: string;
  status?: string;
  tsnHours?: number;
  csnCycles?: number;
  tsoHours?: number;
  lifeLimitHours?: number;
  lifeLimitCycles?: number;
  lifeLimitDate?: string;
  releaseCertNumber?: string;
  installedDate?: string;
}

export interface Cannibalization {
  id: number;
  cannibalizationNumber: string;
  donorAssetCode: string;
  receivingAssetCode: string;
  partNumber: string;
  partSerialNumber: string;
  partNomenclature: string;
  reason: string;
  authorizationBy: string;
  authorizedDate: string;
  status: string;
  removedDate: string;
  installedDate: string;
}

export interface CannibalizationRequest {
  donorAssetId: number;
  receivingAssetId: number;
  partId: number;
  cannibalizationNumber?: string;
  reason?: string;
  authorizationBy?: string;
  authorizedDate?: string;
  status?: string;
  removedDate?: string;
  installedDate?: string;
}

export interface CarryForward {
  id: number;
  assetCode: string;
  defectTitle: string;
  reason: string;
  carriedFromDate: string;
  statusSymbol: string;
  status: string;
  createdDate: string;
}

/** Aircraft type defined once system-wide; code is the 10-digit Modreska code. */
export interface AircraftType {
  id: number;
  code: string;
  name: string;
  manufacturer: string;
  role: string;
  engineCount: number;
  description: string;
}

/** One entry of the parts bank of an aircraft type. */
export interface PartCatalogItem {
  id: number;
  aircraftTypeCode: string;
  aircraftTypeName: string;
  partNumber: string;
  nomenclature: string;
  manufacturer: string;
  lifeLimitHours: number;
  lifeLimitCycles: number;
  assemblyName: string;
  position: string;
}
