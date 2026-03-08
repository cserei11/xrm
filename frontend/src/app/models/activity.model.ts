export interface Activity {
  id?: number;
  subject: string;
  type: string;
  description?: string;
  durationInMinutes: number;
  assigneeName: string;
  partnerId: number;
  version?: number;
}
