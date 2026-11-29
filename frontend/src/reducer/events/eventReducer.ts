import Event, {
  CreateEvent,
  EventStatus,
  EventType,
  UpdateEvent,
} from "@data/events/Event";

export type EventState = {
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
};

export const initialEventState: EventState = {
  uuid: "",
  eventName: "",
  slug: "",
  bannerImg: "",
  description: "",
  eventType: EventType.SIMPLE,
  location: "",
  startDate: "",
  endDate: "",
  status: EventStatus.PLANNING,
};

export type EventAction =
  | { type: "SET_EVENT"; payload: Event }
  | { type: "SET_EVENT_NAME"; payload: string }
  | { type: "SET_SLUG"; payload: string }
  | { type: "SET_DESCRIPTION"; payload: string }
  | { type: "SET_EVENT_TYPE"; payload: EventType }
  | { type: "SET_LOCATION"; payload: string }
  | { type: "SET_START_DATE"; payload: string }
  | { type: "SET_END_DATE"; payload: string }
  | { type: "SET_STATUS"; payload: EventStatus }
  | { type: "RESET" };

function toDateTimeLocal(iso?: string): string {
  if (!iso) return "";
  return iso.slice(0, 16);
}

export function eventReducer(
  state: EventState,
  action: EventAction,
): EventState {
  switch (action.type) {
    case "SET_EVENT":
      return {
        uuid: action.payload.uuid,
        eventName: action.payload.eventName ?? "",
        slug: action.payload.slug ?? "",
        bannerImg: action.payload.bannerImg ?? "",
        description: action.payload.description ?? "",
        eventType: action.payload.eventType ?? EventType.SIMPLE,
        location: action.payload.location ?? "",
        startDate: toDateTimeLocal(action.payload.startDate),
        endDate: toDateTimeLocal(action.payload.endDate),
        status: action.payload.status ?? EventStatus.PLANNING,
      };
    case "SET_EVENT_NAME":
      return { ...state, eventName: action.payload };
    case "SET_SLUG":
      return { ...state, slug: action.payload };
    case "SET_DESCRIPTION":
      return { ...state, description: action.payload };
    case "SET_EVENT_TYPE":
      return { ...state, eventType: action.payload };
    case "SET_LOCATION":
      return { ...state, location: action.payload };
    case "SET_START_DATE":
      return { ...state, startDate: action.payload };
    case "SET_END_DATE":
      return { ...state, endDate: action.payload };
    case "SET_STATUS":
      return { ...state, status: action.payload };
    case "RESET":
      return initialEventState;
    default:
      return state;
  }
}

export function createEventPayload(state: EventState): CreateEvent {
  return {
    eventName: state.eventName,
    slug: state.slug,
    location: state.location,
    ...(state.description ? { description: state.description } : {}),
    ...(state.eventType ? { eventType: state.eventType } : {}),
    ...(state.startDate ? { startDate: state.startDate } : {}),
    ...(state.endDate ? { endDate: state.endDate } : {}),
  };
}

export function updateEventPayload(
  state: EventState,
  initial: Event,
): UpdateEvent {
  const payload: UpdateEvent = {
    uuid: state.uuid,
    location: state.location,
  };

  if (state.eventName !== initial.eventName) {
    payload.eventName = state.eventName;
  }
  if (state.slug !== initial.slug) {
    payload.slug = state.slug;
  }
  if (state.description !== (initial.description ?? "")) {
    payload.description = state.description;
  }
  if (state.eventType !== initial.eventType) {
    payload.eventType = state.eventType;
  }
  if (state.status !== initial.status) {
    payload.status = state.status;
  }
  if (state.startDate !== toDateTimeLocal(initial.startDate)) {
    payload.startDate = state.startDate || undefined;
  }
  if (state.endDate !== toDateTimeLocal(initial.endDate)) {
    payload.endDate = state.endDate || undefined;
  }

  return payload;
}