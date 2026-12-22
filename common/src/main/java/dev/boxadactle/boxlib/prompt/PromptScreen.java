package dev.boxadactle.boxlib.prompt;

import dev.boxadactle.boxlib.function.Consumer2;
import dev.boxadactle.boxlib.gui.config.BOptionHelper;
import dev.boxadactle.boxlib.util.ClientUtils;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.layouts.FrameLayout;
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;


/** Base screen for prompts that return a typed value or a cancellation result. */
public abstract class PromptScreen<T> extends Screen implements BOptionHelper {
    Screen parent;
    Consumer2<Boolean, T> dataConsumer;

    Button okButton;

    protected HeaderAndFooterLayout layout = new HeaderAndFooterLayout(this);
    protected FrameLayout frame;

    /** Creates a prompt that returns to {@code parent} when accepted or dismissed. */
    protected PromptScreen(Screen parent) {
        super(Component.literal("BoxLib prompt screen"));

        this.parent = parent;
    }

    /** @return the value produced by this screen when accepted */
    protected abstract T getData();

    /** @return whether the current input can be accepted */
    protected abstract boolean allowContinue();

    protected boolean hasButtons() {
        return true;
    }

    /** Supplies the callback invoked with acceptance state and the resulting value. */
    public void onData(Consumer2<Boolean, T> dataConsumer) {
        this.dataConsumer = dataConsumer;
    }

    protected void closeScreen(boolean hasData) {
        ClientUtils.setScreen(parent);

        if (dataConsumer != null) {
            if (hasData && !allowContinue()) {
                hasData = false;
            }

            dataConsumer.accept(hasData, hasData ? getData() : null);
        }
    }

    @Override
    public void onClose() {
        closeScreen(false);
    }

    protected int getStartX() {
        return this.width / 2 - getPadding() / 2 - getButtonWidth(BOptionHelper.ButtonType.SMALL);
    }

    protected int getStartY() {
        return this.height / 2 + 50;
    }

    @Override
    protected void init() {
        frame = new FrameLayout(width / 4, height / 4, width / 2, height / 2);

        frame.addChild(layout);

        if (hasButtons()) {
            LinearLayout linearLayout = layout.addToFooter(LinearLayout.horizontal().spacing(BOptionHelper.padding()));

            // cancel button
            linearLayout.addChild(createCancelButton((b) -> closeScreen(false)));

            // ok button
            okButton = linearLayout.addChild(createOkButton((b) -> closeScreen(true)));
        }

        frame.visitWidgets(this::addRenderableWidget);
        frame.arrangeElements();
    }

    @Override
    public void tick() {
        if (okButton != null) okButton.active = allowContinue();
    }
}
