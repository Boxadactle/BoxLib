package dev.boxadactle.boxlib.command.api;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boxadactle.boxlib.command.BCommandManager;
import dev.boxadactle.boxlib.command.BCommandSourceStack;

/** Base for command nodes that parse one Brigadier argument before invoking a handler. */
public abstract class BArgumentSubcommand<T> extends BSubcommand {

    @Override
    public ArgumentBuilder<BCommandSourceStack, ?> getSubcommand() {
        return BCommandManager.argument(getName(), getType());
    }

    @Override
    protected void build(ArgumentBuilder<BCommandSourceStack, ?> builder) {
        builder.executes(context -> {
            T argument = getArgument(context);

            return getExecutor().run(context, argument);
        });
    }

    /** @return the Brigadier argument name exposed to command registration */
    protected abstract String getName();

    /** @return the Brigadier parser used to read this node's argument */
    protected abstract ArgumentType<T> getType();

    /** @return handler invoked after the argument has been parsed */
    protected abstract CommandExecutor<T> getExecutor();

    /** Extracts this node's parsed value from the command context. */
    protected abstract T getArgument(CommandContext<BCommandSourceStack> context);
}
