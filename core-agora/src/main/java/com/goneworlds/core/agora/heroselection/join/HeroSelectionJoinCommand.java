package com.goneworlds.core.agora.heroselection.join;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 10/09/2025
 */

public class HeroSelectionJoinCommand extends Command {

    protected HeroSelectionJoinCommand() {
        super("heroselection");
    }

    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String commandLabel, @NotNull String @NotNull [] args) {
        return sender instanceof Player player;
    }
}
