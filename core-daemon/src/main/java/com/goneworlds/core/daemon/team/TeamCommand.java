package com.goneworlds.core.daemon.team;

import com.goneworlds.core.daemon.player.GamePlayer;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 19/07/2024
 */

@Singleton
public class TeamCommand extends Command {
    private final TeamService teamService;

    @Inject
    public TeamCommand(TeamService teamService) {
        super("team");
        this.teamService = teamService;
    }

    @Override
    public boolean execute(
            @NotNull CommandSender sender,
            @NotNull String commandLabel,
            @NotNull String[] args
    ) {
        Component message = Component.text("Teams: ", NamedTextColor.WHITE).append(Component.newline());

        for (Team team : this.teamService.getTeams()) {
            message = message.append(team.name()).append(Component.newline());
            for (GamePlayer player : team.players()) {
                message = message.append(player.coloredDisplayName());
            }
            message = message.append(Component.newline());
        }

        sender.sendMessage(message);
        return true;
    }
}
