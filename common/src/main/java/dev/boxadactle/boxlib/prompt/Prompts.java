package dev.boxadactle.boxlib.prompt;

import dev.boxadactle.boxlib.function.EmptyMethod;
import dev.boxadactle.boxlib.prompt.gui.AlertScreen;
import dev.boxadactle.boxlib.prompt.gui.ConfirmScreen;
import dev.boxadactle.boxlib.prompt.gui.InputScreen;
import dev.boxadactle.boxlib.prompt.gui.number.IntegerScreen;
import dev.boxadactle.boxlib.util.ClientUtils;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.function.Consumer;

/** Convenience methods for opening common client prompt screens and receiving their results. */
public class Prompts {

    /** Opens a prompt and routes its accepted value or cancellation to the supplied callbacks. */
    public static <T> void showPrompt(
            PromptScreenProvider<T> promptScreenClass,
            Screen parent,
            Component message,
            Consumer<T> dataConsumer,
            EmptyMethod noData
    ) {
        PromptScreen<T> screen = promptScreenClass.get(parent, message);

        screen.onData((b, data) -> {
            if (b) {
                dataConsumer.accept(data);
            } else {
                noData.accept();
            }
        });

        ClientUtils.setScreen(screen);
    }

    /** Shows a message with a single acknowledgement button. */
    public static void alert(Screen parent, Component message) {
        showPrompt(AlertScreen::new, parent, message, (data) -> {}, () -> {});
    }

    /** Shows a yes/no prompt; cancellation is reported as {@code false}. */
    public static void confirm(Screen parent, Component message, Consumer<Boolean> consumer) {
        showPrompt(ConfirmScreen::new, parent, message, consumer, () -> consumer.accept(false));
    }

    /** Shows a text input prompt; cancellation is reported as an empty string. */
    public static void prompt(Screen parent, Component message, Consumer<String> consumer) {
        showPrompt(InputScreen::new, parent, message, consumer, () -> consumer.accept(""));
    }

    /** Shows a numeric prompt created by {@code provider}; cancellation is reported as {@code null}. */
    public static <T extends Number> void promptNumber(PromptScreenProvider<T> provider, Screen parent, Component message, Consumer<T> consumer) {
        showPrompt(provider, parent, message, consumer::accept, () -> consumer.accept(null));
    }

    /** Shows an integer input prompt; cancellation is reported as {@code null}. */
    public static void promptInteger(Screen parent, Component message, Consumer<Integer> consumer) {
        promptNumber(IntegerScreen::new, parent, message, consumer);
    }

    /** Creates a prompt screen for a parent screen and message. */
    @FunctionalInterface
    public interface PromptScreenProvider<T> {
        /** @return prompt screen configured with the supplied parent and message */
        PromptScreen<T> get(Screen parent, Component message);
    }

}
