import styles from "./Calendar.module.scss";
import { useEffect, useReducer, useState } from "react";
import { SummaryEvent } from "@data/events/Event";
import useEventService from "@service/events/useEventService";
import { initialPageState, pageReducer } from "@reducer/pageReducer";
import { ImageSVG } from "@/assets/svg";
import { useEventContext } from "@context/EventContext/useEventContext";

function Calendar() {
  const [page, pageDispatch] = useReducer(
    pageReducer,
    initialPageState,
  );
  const [events, setEvents] = useState<SummaryEvent[]>([]);
  const [loading, setLoading] = useState<boolean>(false);
  const { selectEvent } = useEventContext()
  const { getEvents } = useEventService();

  useEffect(() => {
    const fetchEvents = async (pageNumber: number) => {
      setLoading(true);

      try {
        const response = await getEvents(
          pageNumber,
          12,
          "startDate,asc",
        );

				pageDispatch({
					type: "SET_PAGE_MAX",
					payload: response.page.totalPages,
				});
				setEvents((prev) => {
					if (pageNumber === 0) {
						return response.content;
					}

					const existingIds = new Set(
						prev.map((item) => item.uuid),
					);

					const uniqueNew = response.content.filter(
						(item) => !existingIds.has(item.uuid),
					);

					return [...prev, ...uniqueNew];
				});
      } finally {
        setLoading(false);
      }
    };

    fetchEvents(page.number);
  }, [page.number, getEvents]);

  const handleEvent = async (eventUuid : string) => {
    selectEvent(eventUuid);
  }

  return (
    <div className={styles.background}>
      <div className={styles.headerBackground}>
        <div className={styles.header}>
          <h1 className={styles.title}>Eventos ativos</h1>
        </div>
      </div>

      <ul className={styles.list}>
        {events.map((event) => (
          <li key={event.uuid} onClick={() => handleEvent(event.uuid)}>
            <div className={styles.frame}>
              {event.bannerImg ? (
                <img
                  src={event.bannerImg}
                  alt={event.eventName}
                  className={styles.imageFrame}
                />
              ) : (
                <ImageSVG />
              )}
            </div>

            <div className={styles.itemFooter}>
              <p className={styles.name}>{event.eventName}</p>

              {event.location && (
                <p className={styles.location}>
                  {event.location}
                </p>
              )}
            </div>
          </li>
        ))}
      </ul>

      {!loading && events.length === 0 && (
        <p className={styles.emptyMessage}>
          Nenhum evento ativo no momento.
        </p>
      )}
    </div>
  );
}

export default Calendar;