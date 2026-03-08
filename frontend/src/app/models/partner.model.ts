export enum PartnerStatus {
  ACTIVE = 'ACTIVE',
  INACTIVE = 'INACTIVE'
}

export enum Qualification {
  AKTIV = 'AKTIV',
  KULFOLDI = 'KULFOLDI',
  TOP = 'TOP',
  EXPORT = 'EXPORT'
}

export interface Partner {
  id?: number;
  name: string;
  taxNumber: string;
  headquarters: string;
  status: PartnerStatus | string;
  qualifications: Qualification[] | string[];
  version?: number;
}
