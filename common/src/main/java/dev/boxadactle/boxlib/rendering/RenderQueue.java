package dev.boxadactle.boxlib.rendering;

import dev.boxadactle.boxlib.function.Provider;
import oshi.util.tuples.Pair;

/** Registers or removes 3D debug renderers managed by BoxLib. */
public class RenderQueue {

    /** Adds a renderer that is rendered each frame until it requests disposal. */
    public static void addRenderer(Renderer3D<?> renderer) {
        RenderImpl.renderers.add(renderer);
    }

    /**
     * Adds a provider that supplies a renderer and whether it should remain registered.
     * The provider is queried on each render pass; a false second pair value removes it.
     */
    public static void addRenderer(Provider<Pair<Renderer3D<?>, Boolean>> provider) {
        RenderImpl.renderProviders.add(provider);
    }

    /** Removes a previously registered renderer. */
    public static void removeRenderer(Renderer3D<?> renderer) {
        RenderImpl.renderers.remove(renderer);
    }

}
