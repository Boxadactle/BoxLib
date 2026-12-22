package dev.boxadactle.boxlib.command.api.subcommand;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.ArgumentBuilder;
import dev.boxadactle.boxlib.command.BCommandManager;
import dev.boxadactle.boxlib.command.BCommandSourceStack;
import dev.boxadactle.boxlib.command.api.BSubcommand;

/** A literal command node that runs a Brigadier command when executed. */
public class BasicSubcommand extends BSubcommand {
    String name;

    Command<BCommandSourceStack> executor;

    /** Creates a literal node with its execution callback. */
    public BasicSubcommand(String name, Command<BCommandSourceStack> executor) {
        this.name = name;
        this.executor = executor;
    }

    @Override
    public ArgumentBuilder<BCommandSourceStack, ?> getSubcommand() {
        return BCommandManager.literal(name);
    }

    @Override
    protected void build(ArgumentBuilder<BCommandSourceStack, ?> builder) {
        builder.executes(executor);
    }
}
