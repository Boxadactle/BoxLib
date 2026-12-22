package dev.boxadactle.boxlib.events;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/** Factory for lightweight events whose registered listeners are called through a generated invoker. */
public class BoxEvents {

    /**
     * Creates an event backed by an invoker built from the current listener array.
     * Registering a listener rebuilds the invoker so subsequent calls include it.
     *
     * @param type listener interface or class, used to create a correctly typed array
     * @param invokerFactory builds the invoker from the registered listeners
     * @param <T> listener and invoker type
     * @return an event that accepts listeners and exposes the generated invoker
     */
    @SuppressWarnings("unchecked")
    public static <T> BoxHook<T> create(Class<T> type, InvokerFactory<T> invokerFactory) {
        return new BoxHook<T>() {
            private final List<T> listeners = new ArrayList<>();
            private T invoker = invokerFactory.create(listeners.toArray((T[]) Array.newInstance(type, 0)));

            @Override
            public void register(T listener) {
                listeners.add(listener);
                invoker = invokerFactory.create(listeners.toArray((T[]) Array.newInstance(type, 0)));
            }

            @Override
            public T invoker() {
                return invoker;
            }
        };
    }

    /** Builds an event invoker from the listeners registered so far. */
    public interface InvokerFactory<T> {
        /**
         * Creates the object clients call to dispatch the event to listeners.
         *
         * @param listeners snapshot of currently registered listeners
         * @return invoker for dispatching the event
         */
        T create(T[] listeners);
    }

}
