export default interface User {
  uuid: string;
  firstName: string;
  userRole: UserRole;
}

export default interface UserSummary {
  uuid: string;
  fullname: string;
  userRole: UserRole;
}

export interface SignupVoluntary {
  username: string;
  password: string;
  fullname: string;
  associationKey: string;
}

export interface LoginVoluntary {
  username: string;
  password: string;
}

export enum UserRole {
  USER = "user",
  MANAGEMENT = "management",
  ADMIN = "admin",
}
