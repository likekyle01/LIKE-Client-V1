package com.likekyle.client.manager;

import com.likekyle.client.event.Event;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.*;

public class EventManager {
    private final Map<Class<? extends Event>, List<EventListener>> listeners = new HashMap<>();

    public void register(Object listener) {
        for (Method method : listener.getClass().getDeclaredMethods()) {
            if (!method.isAnnotationPresent(Subscribe.class)) continue;
            if (method.getParameterCount() != 1) continue;

            Class<?> eventType = method.getParameterTypes()[0];
            if (!Event.class.isAssignableFrom(eventType)) continue;

            method.setAccessible(true);
            listeners.computeIfAbsent((Class<? extends Event>) eventType, k -> new ArrayList<>())
                    .add(new EventListener(listener, method));
        }
    }

    public void unregister(Object listener) {
        listeners.values().forEach(list -> list.removeIf(el -> el.instance == listener));
    }

    public void dispatch(Event event) {
        List<EventListener> eventListeners = listeners.get(event.getClass());
        if (eventListeners != null) {
            for (EventListener listener : eventListeners) {
                try {
                    listener.method.invoke(listener.instance, event);
                } catch (IllegalAccessException | InvocationTargetException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
    @java.lang.annotation.Target(java.lang.annotation.ElementType.METHOD)
    public @interface Subscribe {}

    private static class EventListener {
        Object instance;
        Method method;

        EventListener(Object instance, Method method) {
            this.instance = instance;
            this.method = method;
        }
    }
}
