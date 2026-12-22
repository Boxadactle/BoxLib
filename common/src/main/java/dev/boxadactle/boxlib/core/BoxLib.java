package dev.boxadactle.boxlib.core;

import dev.boxadactle.boxlib.util.GuiUtils;
import dev.boxadactle.boxlib.util.ModLogger;
import dev.boxadactle.boxlib.util.RenderUtils;
import net.minecraft.client.Minecraft;

/** Entry point for initializing BoxLib and accessing its shared logger. */
public class BoxLib {

    public static ModLogger LOGGER = new ModLogger(ModConstants.MOD_NAME);

    /** Initializes BoxLib's client-side GUI integrations and logs the loaded version. */
    public static void init() {
        GuiUtils.init();

        BoxLib.LOGGER.info("Initialized %s", ModConstants.MOD_NAME + " v" + ModConstants.VERSION);
    }

    /**
     * Constructs a class through its public no-argument constructor.
     *
     * @param tClass class to instantiate
     * @param <T> constructed type
     * @return a new instance of {@code tClass}
     * @throws IllegalStateException if construction fails or no public no-argument constructor exists
     */
    public static <T> T initializeClass(Class<T> tClass) {
        T a;
        try {
            a = tClass.getConstructor().newInstance();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }

        return a;
    }

}
