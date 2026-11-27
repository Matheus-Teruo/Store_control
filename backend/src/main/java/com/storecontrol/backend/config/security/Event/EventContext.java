package com.storecontrol.backend.config.security.Event;

import com.storecontrol.backend.models.events.Event;
import com.storecontrol.backend.models.users.Voluntary;

public final class EventContext {
    private static final ThreadLocal<Event> CURRENT_EVENT = new ThreadLocal<>();
    private static final ThreadLocal<Voluntary> CURRENT_VOLUNTEER = new ThreadLocal<>();

    private EventContext() {}

    public static void setCurrentEvent(Event event) {
        CURRENT_EVENT.set(event);
    }

    public static Event getCurrentEventOrNull() {
        return CURRENT_EVENT.get();
    }

    public static void setCurrentVolunteer(Voluntary volunteer) {
        CURRENT_VOLUNTEER.set(volunteer);
    }

    public static Voluntary getCurrentVolunteerOrNull() {
        return CURRENT_VOLUNTEER.get();
    }

    public static void clear() {
        CURRENT_EVENT.remove();
        CURRENT_VOLUNTEER.remove();
    }
}
