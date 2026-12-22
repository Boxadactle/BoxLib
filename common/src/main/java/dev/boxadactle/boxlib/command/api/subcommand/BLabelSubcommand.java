package dev.boxadactle.boxlib.command.api.subcommand;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.ArgumentBuilder;
import dev.boxadactle.boxlib.command.BCommandManager;
import dev.boxadactle.boxlib.command.BCommandSourceStack;
import dev.boxadactle.boxlib.command.api.BSubcommand;

/** A literal grouping node that may run a callback itself and owns a child subcommand. */
public class BLabelSubcommand extends BSubcommand {
    String name;
    Command<BCommandSourceStack> executor;

    /** Creates a literal node with an optional callback and one child node. */
    public BLabelSubcommand(String name, Command<BCommandSourceStack> executor, BSubcommand sub) {
        this.name = name;
        this.executor = executor;

        registerSubcommand(sub);
    }

    /** Creates a literal grouping node that only exposes the supplied child node. */
    public BLabelSubcommand(String name, BSubcommand sub) {
        this(name, null, sub);
    }

    @Override
    protected ArgumentBuilder<BCommandSourceStack, ?> getSubcommand() {
        return BCommandManager.literal(name);
    }

    @Override
    protected void build(ArgumentBuilder<BCommandSourceStack, ?> builder) {
        if (executor != null) {
            builder.executes(executor);
        }
    }
}
