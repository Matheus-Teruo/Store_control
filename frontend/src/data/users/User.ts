export default interface User {
  uuid: string;
  firstName: string;
  userRole: UserRole;
}

export interface UserDetails {
  uuid: string;
  username: string;
  fullname: string;
  userRole: UserRole;
}

export interface UserSummary {
  uuid: string;
  fullname: string;
  userRole: UserRole;
}

export interface SignupUser {
  username: string;
  password: string;
  fullname: string;
  associationKey: string;
}

export interface LoginUser {
  username: string;
  password: string;
}

export interface UserUpdate {
  uuid: string;
  username: string;
  password: string; 
  fullname: string;
}

export enum UserRole {
  USER = "user",
  MANAGEMENT = "management",
  ADMIN = "admin",
}
