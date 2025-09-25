package com.goneworlds.core.agora.heroselection.join;

import com.google.inject.Inject;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 10/09/2025
 */

public class HeroSelectionJoinCommand extends Command {
    private final HeroSelectionJoinService heroSelectionJoinService;

    @Inject
    protected HeroSelectionJoinCommand(HeroSelectionJoinService heroSelectionJoinService) {
        super("heroselection");
        this.heroSelectionJoinService = heroSelectionJoinService;
    }

    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String commandLabel, @NotNull String @NotNull [] args) {
        if (!(sender instanceof Player player)) {
            return false;
        }
        this.heroSelectionJoinService.joinHeroSelection(player);
        return true;
    }
}
