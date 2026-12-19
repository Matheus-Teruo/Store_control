import { isApiError } from "@/utils/checkApiResponse";
import Event from "@data/events/Event";
import Voluntary from "@data/users/Voluntary";
import useVoluntaryService from "@service/users/useVoluntaryService";
import { useCallback, useEffect, useState } from "react";
import { EventContext } from "./useEventContext";
import useEventService from "@service/events/useEventService";

const LOCAL_EVENT_STORAGE_KEY = "selectedEvent";
const LOCAL_VOLUNTARY_STORAGE_KEY = "selectedEvent";

function EventProvider({ children }: { children: React.ReactNode }) {
  const [event, setEvent] = useState<Event | null>(null);
  const [voluntary, setVoluntary] = useState<Voluntary | "notRelated" | null>(null);
  const { getEventSilent } = useEventService();
  const { getVoluntaryByEventUuid } = useVoluntaryService();

  const selectEvent = async (eventUuid: string) => {
    if (eventUuid !== "") {
      const eventResponse = await getEventSilent(eventUuid);
      const voluntaryResponse = await getVoluntaryByEventUuid(eventUuid);
      if (eventResponse) {
        setEvent(eventResponse);
        setVoluntary(voluntaryResponse);
        localStorage.setItem(LOCAL_EVENT_STORAGE_KEY, JSON.stringify(eventResponse));
        localStorage.setItem(LOCAL_VOLUNTARY_STORAGE_KEY, JSON.stringify(eventResponse));
      }
    }
  };

  const checkFunction = useCallback(async (eventUuid : string) => {
    const event: Event | null = JSON.parse(
      localStorage.getItem(LOCAL_EVENT_STORAGE_KEY) || "null"
    );

    const voluntary: Voluntary | "notRelated" | null = JSON.parse(
      localStorage.getItem(LOCAL_VOLUNTARY_STORAGE_KEY) || "null"
    );


    if (event !== null) {
      setEvent(event);
      setVoluntary(voluntary);
    }
    try {
      const eventResponse = await getEventSilent(eventUuid);
      const voluntaryResponse = await getVoluntaryByEventUuid(eventUuid);
      if (eventResponse) {
        setEvent(eventResponse);
        setVoluntary(voluntaryResponse);
      }
    } catch (error) {
      if (isApiError(error)) {
        setVoluntary("notRelated")
        return
      }
      setVoluntary("notRelated");
      console.log(error);
    }
  }, [getEventSilent, getVoluntaryByEventUuid]);

  const unselectEvent = () => {
    setEvent(null);
    setVoluntary(null);
    localStorage.setItem(LOCAL_EVENT_STORAGE_KEY, JSON.stringify(null));
    localStorage.setItem(LOCAL_VOLUNTARY_STORAGE_KEY, JSON.stringify(null));
  };

  useEffect(() => {
    if (event) checkFunction(event?.uuid);
  }, [event, checkFunction]);

  return (
    <EventContext.Provider
      value={{
        event,
        voluntary,
        selectEvent,
        checkFunction,
        unselectEvent,
      }}
    >
      {children}
    </EventContext.Provider>
  );
}

export default EventProvider;
