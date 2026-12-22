package dev.boxadactle.boxlib.command.api;

import com.mojang.brigadier.context.CommandContext;
import dev.boxadactle.boxlib.command.BCommandSourceStack;

/** Handles a command after its node has parsed an optional typed argument. */
@FunctionalInterface
public interface CommandExecutor<T> {

    /**
     * Runs the command handler.
     *
     * @param context Brigadier context, including the command source and parsed arguments
     * @param arg parsed argument value
     * @return Brigadier command result code
     */
    int run(CommandContext<BCommandSourceStack> context, T arg);

}
