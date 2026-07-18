package com.silentstrike.events;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EventBus {
    public interface Listener<T> {
        void onEvent(T event);
    }

    private static final EventBus INSTANCE = new EventBus();
    public static EventBus get() { return INSTANCE; }

    private final Map<Class<?>, List<Listener<?>>> listeners = new HashMap<>();

    public <T> void subscribe(Class<T> eventType, Listener<T> listener) {
        listeners.computeIfAbsent(eventType, k -> new ArrayList<>()).add(listener);
    }

    @SuppressWarnings("unchecked")
    public <T> void publish(T event) {
        List<Listener<?>> list = listeners.get(event.getClass());
        if (list == null) return;
        for (Listener<?> l : list) {
            ((Listener<T>) l).onEvent(event);
        }
    }
}
