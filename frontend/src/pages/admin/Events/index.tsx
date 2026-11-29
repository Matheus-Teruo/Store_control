import Button from "@/components/utils/Button";
import styles from "./Events.module.scss";
import { isAdmin, isUserLogged, isUserUnlogged } from "@/utils/checkAuthentication";
import { useUserContext } from "@context/UserContext/useUserContext";
import { SummaryEvent } from "@data/events/Event";
import { formReducer, initialFormState } from "@reducer/formReducer";
import { initialPageState, pageReducer } from "@reducer/pageReducer";
import useEventService from "@service/events/useEventService";
import { useCallback, useEffect, useReducer, useState } from "react";
import { useNavigate } from "react-router-dom";
import { EditSVG, PlusSVG } from "@/assets/svg";
import PageSelect from "@/components/selects/PageSelect";
import FormEvent from "./FormEvent";

function Events() {
  const [events, setEvents] = useState<SummaryEvent[]>([]);
  const [page, pageDispatch] = useReducer(pageReducer, initialPageState);
  const [formState, formDispatch] = useReducer(formReducer, initialFormState);
  const { getEvents } = useEventService();
  const { user } = useUserContext();
  const navigate = useNavigate();

  const fetchEvents = useCallback(async () => {
    const response = await getEvents(page.number, undefined, "eventName,asc");
    setEvents(response.content);
    pageDispatch({
      type: "SET_PAGE_MAX",
      payload: response.page.totalPages,
    });
  }, [page.number, getEvents]);

  useEffect(() => {
    if (isUserLogged(user) && isAdmin(user)) {
      fetchEvents();
    } else if (isUserUnlogged(user)) {
      navigate("/");
    }
  }, [user, navigate, fetchEvents]);

  const handleFormShow = () => {
    formDispatch({ type: "SET_FALSE" });
    fetchEvents();
  };

  return (
    <div className={styles.body}>
      <li key={"header"} className={styles.listHeader}>
        <p>Nome do evento</p>
        <p>Local</p>
        <p className={styles.propAligned}>Status</p>
        <p className={styles.propAligned}>Editar</p>
      </li>
      <ul className={styles.main}>
        {events.map((event, index) => (
          <li
            key={event.uuid}
            className={`${index % 2 === 0 ? styles.itemPair : styles.itemOdd}`}
          >
            <p>{event.eventName}</p>
            <p>{event.location || "-"}</p>
            <Button
              className={styles.eventEdit}
              onClick={() =>
                formDispatch({ type: "SET_UPDATE", payload: event.uuid })
              }
            >
              <EditSVG size={16} />
            </Button>
          </li>
        ))}
        <li key={"add"}>
          <Button
            className={styles.newEvent}
            onClick={() => formDispatch({ type: "SET_CREATE" })}
          >
            <PlusSVG size={18} />
            <p>Evento</p>
          </Button>
        </li>
      </ul>
      <PageSelect value={page.number} max={page.max} dispatch={pageDispatch} />
      {formState.show && (
        <FormEvent
          type={formState.type}
          hide={handleFormShow}
          uuid={formState.uuid}
        />
      )}
    </div>
  );
}

export default Events;