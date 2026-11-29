export default interface Event {
  uuid: string;
  eventName: string;
  slug: string;
  bannerImg: string;
  description: string;
  eventType: EventType;
  location: string;
  startDate: string;
  endDate: string;
  status: EventStatus;
}

export interface SummaryEvent {
  uuid: string;
  eventName: string;
  slug: string;
  bannerImg: string;
  location: string;
  startDate: string;
  endDate: string;
  status: EventStatus;
}

export interface CreateEvent {
  eventName: string;
  slug: string;
  description?: string;
  eventType?: EventType;
  location: string;
  startDate?: string;
  endDate?: string;
}

export interface UpdateEvent {
  uuid: string;
  eventName?: string;
  slug?: string;
  description?: string;
  eventType?: string;
  status?: string;
  location: string;
  startDate?: string;
  endDate?: string;
}

export enum EventType {
  SIMPLE = "simple",
  ORDER = "order",
  TOKEN = "token",
}

export enum EventStatus {
  PLANNING = "planning",
  ACTIVE = "active",
  FINISHED = "finished",
}