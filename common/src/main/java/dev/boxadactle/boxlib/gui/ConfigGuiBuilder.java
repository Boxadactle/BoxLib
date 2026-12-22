package dev.boxadactle.boxlib.gui;

import dev.boxadactle.boxlib.function.Function2;
import dev.boxadactle.boxlib.gui.config.BConfigList;
import dev.boxadactle.boxlib.gui.config.BOptionEntry;
import dev.boxadactle.boxlib.gui.config.BOptionScreen;
import dev.boxadactle.boxlib.gui.config.widget.button.BCustomButton;
import dev.boxadactle.boxlib.gui.config.widget.field.BStringField;
import dev.boxadactle.boxlib.gui.config.widget.label.BCenteredLabel;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

/** Fluent builder for a {@link BOptionScreen} containing common config controls. */
public class ConfigGuiBuilder {

    /** Starts a config screen builder with a parent screen. */
    public static Builder builder(Screen parent, Component name) {
        return new Builder(parent, name);
    }

    /** Starts a config screen builder without a parent screen. */
    public static Builder builder(Component name) {
        return new Builder(null, name);
    }

    /** Collects option rows and footer behavior before constructing the screen. */
    public static class Builder {
        Component name;
        Screen parent;

        List<BConfigList.ConfigEntry> entries = new ArrayList<>();

        Function2<LinearLayout, Screen, Button> footerProvider;

        /** Creates a builder with its parent and title. */
        public Builder(Screen parent, Component name) {
            this.parent = parent;
            this.name = name;
        }

        /** Adds one option to a row. */
        public Builder addEntry(BOptionEntry<?> entry) {
            this.entries.add(new BConfigList.SingleEntry(entry));
            return this;
        }

        /** Adds a custom row implementation. */
        public Builder addCustomEntry(BConfigList.ConfigEntry entry) {
            this.entries.add(entry);
            return this;
        }

        /** Adds two options side by side in one row. */
        public Builder addDoubleEntry(BOptionEntry<?> entry1, BOptionEntry<?> entry2) {
            this.entries.add(new BConfigList.DoubleEntry(entry1, entry2));
            return this;
        }

        /** Adds a button row that runs {@code onClick} when pressed. */
        public Builder addButton(Component message, Runnable onClick) {
            entries.add(new BConfigList.SingleEntry(BCustomButton.create(message, onClick)));
            return this;
        }

        /** Adds a centered label row. */
        public Builder addLabel(Component message) {
            entries.add(new BConfigList.SingleEntry(new BCenteredLabel(message)));
            return this;
        }

        /** Adds a text input row and sends accepted values to {@code consumer}. */
        public Builder addInput(String value, Consumer<String> consumer) {
            entries.add(new BConfigList.SingleEntry(new BStringField(value, consumer)));
            return this;
        }

        /** Sets a footer factory with access to both the layout and parent screen. */
        public Builder setFooterProvider(Function2<LinearLayout, Screen, Button> footerProvider) {
            this.footerProvider = footerProvider;
            return this;
        }

        /** Sets a footer factory that receives only the parent screen. */
        public Builder setFooterProvider(Function<Screen, Button> footerProvider) {
            return setFooterProvider((layout, screen) -> layout.addChild(footerProvider.apply(screen)));
        }

        /** Builds the configured screen; by default its footer has a Done button. */
        public BOptionScreen build() {
            return new BOptionScreen(parent, name) {
                @Override
                protected void initFooter(LinearLayout layout) {
                    if (footerProvider != null) {
                        footerProvider.accept(layout, parent);
                    } else {
                        layout.addChild(createDoneButton(parent));
                    }
                }

                @Override
                protected void addOptions() {
                    entries.forEach(this::addConfigLine);
                }
            };
        }
    }

}
