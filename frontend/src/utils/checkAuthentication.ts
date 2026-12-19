import SummaryFunction from "@data/users/Function";
import User, { UserRole } from "@data/users/User";
import Voluntary, { VoluntaryRole } from "@data/users/Voluntary";

export function isUserLogged(user: User | null | "unlogged"): user is User {
  return user !== null && user !== "unlogged";
}

export function isUserUnlogged(
  user: User | null | "unlogged",
): user is "unlogged" {
  return user !== null && user === "unlogged";
}

export function isVoluntaryLogged(voluntary: Voluntary | null | "notRelated"): voluntary is Voluntary {
  return voluntary !== null && voluntary !== "notRelated";
}

export function isVoluntaryUnlogged(
  voluntary: Voluntary | null | "notRelated",
): voluntary is "notRelated" {
  return voluntary !== null && voluntary === "notRelated";
}

export function hasFunction(
  userFunction: SummaryFunction | null | undefined,
  admin?: VoluntaryRole,
): userFunction is SummaryFunction {
  return (
    (userFunction !== null && userFunction !== undefined) ||
    admin === VoluntaryRole.ADMIN
  );
}

export function isSeller(
  userFunction: SummaryFunction | null | undefined,
  admin?: VoluntaryRole,
): userFunction is SummaryFunction {
  return (
    (userFunction && userFunction.typeOfFunction === "Stand") ||
    admin === VoluntaryRole.ADMIN
  );
}

export function isRegister(
  userFunction: SummaryFunction | null | undefined,
  admin?: VoluntaryRole,
): userFunction is SummaryFunction {
  return (
    (userFunction && userFunction.typeOfFunction === "Register") ||
    admin === VoluntaryRole.ADMIN
  );
}

export function isManager(user: User | null | "unlogged"): user is User {
  return isUserLogged(user) && user.userRole !== UserRole.USER;
}

export function isAdmin(user: User | null | "unlogged"): user is User {
  return isUserLogged(user) && user.userRole === UserRole.ADMIN;
}

export function isEventManager(voluntary: Voluntary | null ): voluntary is Voluntary {
  return voluntary !== null && voluntary.voluntaryRole !== VoluntaryRole.VOLUNTARY;
}

export function isEventAdmin(voluntary: Voluntary | null ): voluntary is Voluntary {
  return voluntary !== null && voluntary.voluntaryRole === VoluntaryRole.ADMIN;
}