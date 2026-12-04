import SummaryFunction from "./Function";

export default interface Voluntary {
  uuid: string;
  summaryFunction?: SummaryFunction;
  voluntaryRole: VoluntaryRole;
}

export interface SummaryVoluntary {
  uuid: string;
  associationUuid: string;
  functionName?: string;
  voluntaryRole: VoluntaryRole;
}

export interface CreateVoluntary {
  associationKey: string;
}

export interface UpdateVoluntaryFunction {
  uuid: string;
  functionUuid: string | null;
}

export interface UpdateVoluntaryRole {
  uuid: string;
  voluntaryRole: VoluntaryRole;
}

export enum VoluntaryRole {
  VOLUNTARY = "voluntary",
  MANAGEMENT = "management",
  ADMIN = "admin",
}
