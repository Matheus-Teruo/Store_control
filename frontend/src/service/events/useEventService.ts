import useAxios from "@/axios/useAxios";
import { useSafeRequest } from "@/axios/useHandleRequest";
import Event, {
  CreateEvent,
  SummaryEvent,
  SummaryEventAdmin,
  UpdateEvent,
} from "@data/events/Event";
import { PaginatedResponse } from "@service/PagesType";
import { useCallback } from "react";

const useEventService = () => {
  const api = useAxios();
  const { safeRequest, silentRequest } = useSafeRequest();

  const createEvent = useCallback(
    async (eventData:   CreateEvent,
): Promise<Event> =>
      safeRequest(() =>
        api.post<Event>("events", eventData).then((res) => res.data),
      ),
    [api, safeRequest],
  );

  const getEvent = useCallback(
    async (eventUuid: string): Promise<Event> =>
      safeRequest(() =>
        api.get<Event>(`events/${eventUuid}`).then((res) => res.data),
      ),
    [api, safeRequest],
  );

  const getEventSilent = useCallback(
    async (eventUuid: string): Promise<Event> =>
      silentRequest(() =>
        api.get<Event>(`events/${eventUuid}`).then((res) => res.data),
      ),
    [api, silentRequest],
  );

  const getEvents = useCallback(
    async (
      page?: number,
      size?: number,
      sort?: string,
    ): Promise<PaginatedResponse<SummaryEvent>> =>
      safeRequest(() =>
        api
          .get<PaginatedResponse<SummaryEvent>>("events", {
            params: { page, size, sort },
          })
          .then((res) => res.data),
      ),
    [api, safeRequest],
  );

  const getEventsAdmins = useCallback(
    async (
      page?: number,
      size?: number,
      sort?: string,
    ): Promise<PaginatedResponse<SummaryEventAdmin>> =>
      safeRequest(() =>
        api
          .get<PaginatedResponse<SummaryEventAdmin>>("events/page-admin", {
            params: { page, size, sort },
          })
          .then((res) => res.data),
      ),
    [api, safeRequest],
  );

  const listEvents = useCallback(
    async (): Promise<SummaryEvent[]> =>
      safeRequest(() =>
        api.get<SummaryEvent[]>("events/list").then((res) => res.data),
      ),
    [api, safeRequest],
  );

  const updateEvent = useCallback(
    async (eventData: UpdateEvent): Promise<Event> =>
      safeRequest(() =>
        api.put<Event>("events", eventData).then((res) => res.data),
      ),
    [api, safeRequest],
  );

  const deleteEvent = useCallback(
    async (eventUuid: string): Promise<void> =>
      safeRequest(() =>
        api.delete<void>(`events/${eventUuid}`).then((res) => res.data),
      ),
    [api, safeRequest],
  );

  return {
    createEvent,
    getEvent,
    getEventsAdmins,
    getEventSilent,
    getEvents,
    listEvents,
    updateEvent,
    deleteEvent,
  };
};

export default useEventService;