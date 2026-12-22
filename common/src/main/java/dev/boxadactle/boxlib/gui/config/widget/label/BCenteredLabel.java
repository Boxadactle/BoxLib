package dev.boxadactle.boxlib.gui.config.widget.label;

import dev.boxadactle.boxlib.util.RenderUtils;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;

/**
 * A centered label widget that extends BLabel.
 * This widget displays a text message centered horizontally.
 */
public class BCenteredLabel extends BLabel {

    /**
     * Constructs a new BCenteredLabel with the specified message.
     * 
     * @param message the text message to display
     */
    public BCenteredLabel(Component message) {
        super(message);
    }

    /**
     * Renders the centered label widget.
     * 
     * @param p_93657_ the GuiGraphicsExtractor instance
     */
    @Override
    public void extractContents(GuiGraphicsExtractor p_93657_) {
        RenderUtils.drawTextCentered(p_93657_, message, this.getX() + this.width / 2, this.getY() + 5);
    }
}
