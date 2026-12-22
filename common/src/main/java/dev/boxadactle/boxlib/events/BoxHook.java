package dev.boxadactle.boxlib.events;

/** A typed event endpoint that accepts listeners and exposes a dispatcher for invoking them. */
public interface BoxHook<T> {

    /** Adds a listener; listeners are retained in registration order. */
    void register(T listener);

    /** @return current invoker that dispatches calls to registered listeners */
    T invoker();

}
