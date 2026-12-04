import Event from "@data/events/Event";
import Voluntary from "@data/users/Voluntary";
import { useContext, createContext } from "react";

interface EventContextType {
  event: Event | null;
  voluntary: Voluntary | "notRelated" | null;
  selectEvent: (eventUuid : string) => void;
  checkFunction: (eventUuid : string) => void;
  unselectEvent: () => void;
}

export const EventContext = createContext<EventContextType | undefined>(
  undefined,
);

export const useEventContext = () => {
  const context = useContext(EventContext);
  if (!context) {
    throw new Error("useEventContext must be used within a EventProvider");
  }
  return context;
};