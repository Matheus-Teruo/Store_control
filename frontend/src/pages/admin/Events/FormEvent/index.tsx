import styles from "./FormEvent.module.scss";
import { useEffect, useReducer, useState } from "react";
import {
  createEventPayload,
  eventReducer,
  EventState,
  initialEventState,
  updateEventPayload,
} from "@reducer/events/eventReducer";
import useEventService from "@service/events/useEventService";
import { CheckSVG, XSVG } from "@/assets/svg";
import { EventStatus, EventType } from "@data/events/Event";
import { MessageType, useAlertsContext } from "@context/AlertsContext/useAlertsContext";
import { useUserContext } from "@context/UserContext/useUserContext";
import ApiError from "@data/Error";
import { isApiError, mapFieldErrors } from "@/utils/checkApiResponse";
import Button from "@/components/utils/Button";
import { ButtonHTMLType } from "@/components/utils/Button/ButtonHTMLType";
import GlassBackground from "@/components/GlassBackground";
import Input from "@/components/utils/ProductInput";

type FormEventProps = {
  type: "create" | "update";
  hide: () => void;
  uuid?: string;
};

const EVENT_TYPE_LABELS: Record<EventType, string> = {
  [EventType.SIMPLE]: "Simples",
  [EventType.ORDER]: "Pedido",
  [EventType.TOKEN]: "Ficha / Token",
};

const EVENT_STATUS_LABELS: Record<EventStatus, string> = {
  [EventStatus.PLANNING]: "Planejamento",
  [EventStatus.ACTIVE]: "Ativo",
  [EventStatus.FINISHED]: "Finalizado",
};

function FormEvent({ type, hide, uuid }: FormEventProps) {
  const [state, dispatch] = useReducer(eventReducer, initialEventState);
  const [initial, setInitial] = useState<EventState>();
  const [confirmDelete, setConfirmDelete] = useState<boolean>(false);
  const [waitingFetch, setWaitingFetch] = useState<
    "create/update" | "delete" | ""
  >("");
  const [touched, setTouched] = useState<boolean>(false);
  const [messageError, setMessageError] = useState<Record<string, string>>({});
  const { addNotification } = useAlertsContext();
  const { getEvent, createEvent, updateEvent, deleteEvent } =
    useEventService();
  const { user } = useUserContext();

  useEffect(() => {
    const fetchEvent = async () => {
      if (type === "update" && uuid) {
        const event = await getEvent(uuid);
        dispatch({ type: "SET_EVENT", payload: event });
        setInitial(event);
      } else if (type === "update" && uuid === undefined) {
        console.error("uuid need to be defined when type is update");
      }
    };

    fetchEvent();
  }, [uuid, type, user, getEvent]);

  const handleCreateSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      setWaitingFetch("create/update");
      setTouched(false);
      const event = await createEvent(createEventPayload(state));
      addNotification({
        title: "Create Event Success",
        message: `Create event: ${event.eventName} (${event.location})`,
        type: MessageType.OK,
      });
      dispatch({ type: "RESET" });
      hide();
    } catch (error: ApiError | any) {
      if (isApiError(error)) setMessageError(mapFieldErrors(error.fields));
    } finally {
      setTouched(true);
      setWaitingFetch("");
    }
  };

  const handleUpdateSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    if (initial) {
      try {
        setWaitingFetch("create/update");
        setTouched(false);
        const event = await updateEvent(updateEventPayload(state, initial));
        addNotification({
          title: "Update Event Success",
          message: `Update event: ${event.eventName} (${event.location})`,
          type: MessageType.OK,
        });
        dispatch({ type: "RESET" });
        hide();
      } catch (error: ApiError | any) {
        if (isApiError(error)) setMessageError(mapFieldErrors(error.fields));
      } finally {
        setTouched(true);
        setWaitingFetch("");
      }
    }
  };

  const handleDeleteSubmit = async () => {
    if (uuid) {
      try {
        setWaitingFetch("delete");
        await deleteEvent(state.uuid);
        addNotification({
          title: "Delete Event Success",
          message: `Delete event ${state.eventName}`,
          type: MessageType.OK,
        });
        dispatch({ type: "RESET" });
        setConfirmDelete(false);
        hide();
      } finally {
        setWaitingFetch("");
      }
    }
  };

  return (
    <>
      <div className={styles.main}>
        <h3>{type === "create" ? "Criar Evento" : "Editar Evento"}</h3>
        <form
          onSubmit={type === "create" ? handleCreateSubmit : handleUpdateSubmit}
        >
          <label htmlFor="eventName">Nome do Evento</label>
          <Input
            type="text"
            id="eventName"
            value={state.eventName}
            onChange={(e) =>
              dispatch({
                type: "SET_EVENT_NAME",
                payload: e.target.value,
              })
            }
            showStatus={touched}
            message={messageError["eventName"]}
            isRequired
          />

          <label htmlFor="slug">Slug</label>
          <Input
            type="text"
            id="slug"
            value={state.slug}
            onChange={(e) =>
              dispatch({
                type: "SET_SLUG",
                payload: e.target.value,
              })
            }
            showStatus={touched}
            message={messageError["slug"]}
            isRequired
          />

          <label htmlFor="location">Local</label>
          <Input
            type="text"
            id="location"
            value={state.location}
            onChange={(e) =>
              dispatch({
                type: "SET_LOCATION",
                payload: e.target.value,
              })
            }
            showStatus={touched}
            message={messageError["location"]}
            isRequired
          />

          <label htmlFor="description">Descrição</label>
          <Input
            type="text"
            id="description"
            value={state.description}
            onChange={(e) =>
              dispatch({
                type: "SET_DESCRIPTION",
                payload: e.target.value,
              })
            }
            showStatus={touched}
            message={messageError["description"]}
          />

          <div className={styles.rowFields}>
            <div className={styles.fieldGroup}>
              <label htmlFor="eventType">Tipo de Evento</label>
              <select
                id="eventType"
                value={state.eventType}
                onChange={(e) =>
                  dispatch({
                    type: "SET_EVENT_TYPE",
                    payload: e.target.value as EventType,
                  })
                }
              >
                {Object.values(EventType).map((eventType) => (
                  <option key={eventType} value={eventType}>
                    {EVENT_TYPE_LABELS[eventType]}
                  </option>
                ))}
              </select>
              {touched && messageError["eventType"] && (
                <span className={styles.errorText}>
                  {messageError["eventType"]}
                </span>
              )}
            </div>

            {type === "update" && (
              <div className={styles.fieldGroup}>
                <label htmlFor="status">Status</label>
                <select
                  id="status"
                  value={state.status}
                  onChange={(e) =>
                    dispatch({
                      type: "SET_STATUS",
                      payload: e.target.value as EventStatus,
                    })
                  }
                >
                  {Object.values(EventStatus).map((status) => (
                    <option key={status} value={status}>
                      {EVENT_STATUS_LABELS[status]}
                    </option>
                  ))}
                </select>
                {touched && messageError["status"] && (
                  <span className={styles.errorText}>
                    {messageError["status"]}
                  </span>
                )}
              </div>
            )}
          </div>

          <div className={styles.rowFields}>
            <div className={styles.fieldGroup}>
              <label htmlFor="startDate">Data de Início</label>
              <Input
                type="datetime-local"
                id="startDate"
                value={state.startDate}
                onChange={(e) =>
                  dispatch({
                    type: "SET_START_DATE",
                    payload: e.target.value,
                  })
                }
                showStatus={touched}
                message={messageError["startDate"]}
              />
            </div>

            <div className={styles.fieldGroup}>
              <label htmlFor="endDate">Data de Término</label>
              <Input
                type="datetime-local"
                id="endDate"
                value={state.endDate}
                onChange={(e) =>
                  dispatch({
                    type: "SET_END_DATE",
                    payload: e.target.value,
                  })
                }
                showStatus={touched}
                message={messageError["endDate"]}
              />
            </div>
          </div>

          <div className={styles.footerButtons}>
            {type === "update" && !confirmDelete && (
              <Button onClick={() => setConfirmDelete(true)}>Excluir</Button>
            )}
            {confirmDelete && (
              <div className={styles.deleteBody}>
                <span>Excluir?</span>
                <Button
                  className={styles.buttonCancelDelete}
                  onClick={() => setConfirmDelete(false)}
                >
                  <XSVG size={16} />
                </Button>
                <Button
                  className={styles.buttonConfirmDelete}
                  onClick={handleDeleteSubmit}
                  loading={waitingFetch === "delete"}
                >
                  <CheckSVG size={16} />
                </Button>
              </div>
            )}
            <div />
            <Button
              type={ButtonHTMLType.Submit}
              loading={waitingFetch === "create/update"}
            >
              {type === "create" ? "Criar" : "Editar"}
            </Button>
          </div>
        </form>
      </div>
      <GlassBackground onClick={hide} />
    </>
  );
}

export default FormEvent;