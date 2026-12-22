package dev.boxadactle.boxlib.rendering;

import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.util.debug.DebugValueAccess;

/** Base for renderers registered with BoxLib's 3D debug render queue. */
@SuppressWarnings("unchecked")
public abstract class Renderer3D<T> {

    protected boolean disposeNextFrame;

    protected int rgba;

    protected boolean xray = false;

    /** Creates a renderer and controls whether it is removed after the next rendered frame. */
    public Renderer3D(boolean disposeNextFrame) {
        this.disposeNextFrame = disposeNextFrame;
    }

    /** Draws this renderer's geometry for the current frame. */
    public abstract void render(double var1, double var3, double var5, DebugValueAccess debugValueAccess, Frustum frustum, float delta);

    /** @return whether this renderer should be discarded after its next frame */
    public boolean disposeNextFrame() {
        return disposeNextFrame;
    }

    /** Sets the renderer color from normalized red, green, blue, and alpha channels. */
    public T setColor(float r, float g, float b, float a) {
        rgba =
                ((int)(a * 255) << 24) |
                ((int)(b * 255) << 16) |
                ((int)(g * 255) << 8)  |
                ((int)(r * 255));
        return (T) this;
    }

    /** Sets the packed ARGB color used by this renderer. */
    public T setColor(int rgba) {
        this.rgba = rgba;
        return (T) this;
    }

    /** Enables or disables depth testing so geometry can render through blocks. */
    public T setXRay(boolean xray) {
        this.xray = xray;
        return (T) this;
    }

    protected Minecraft getMinecraft() {
        return Minecraft.getInstance();
    }

    protected Camera getCamera() {
        return getMinecraft().gameRenderer.mainCamera();
    }
}
