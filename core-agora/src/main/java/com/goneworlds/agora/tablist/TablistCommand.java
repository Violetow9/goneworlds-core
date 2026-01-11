package com.goneworlds.agora.tablist;

import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;
import org.jetbrains.annotations.NotNull;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 11/01/2026
 */

public class TablistCommand extends Command {
    private final Scoreboard scoreboard;
    private final TablistService tablistService;

    @Inject
    public TablistCommand(Scoreboard scoreboard, TablistService tablistService) {
        super("tablist");
        this.scoreboard = scoreboard;
        this.tablistService = tablistService;
    }

    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String commandLabel, @NotNull String @NotNull [] args) {
        if (args.length == 1 && args[0].equalsIgnoreCase("debug")) {
            sender.sendMessage(text("=== Tablist Debug ===", NamedTextColor.GOLD));
            sender.sendMessage(Component.empty());

            for (TablistRole tablistRole : TablistRole.values()) {
                Team team = scoreboard.getTeam(tablistRole.teamName());

                Component teamInfo = text()
                        .append(text("• ", NamedTextColor.GRAY))
                        .append(text(tablistRole.name(), tablistRole.color()))
                        .append(text(" [" + tablistRole.teamName() + "]", NamedTextColor.DARK_GRAY))
                        .build();

                sender.sendMessage(teamInfo);

                if (team != null && !team.getEntries().isEmpty()) {
                    for (String entry : team.getEntries()) {
                        Player player = Bukkit.getPlayerExact(entry);
                        String status = player != null && player.isOnline() ? "✓" : "✗";

                        sender.sendMessage(text()
                                .append(text("  └ ", NamedTextColor.DARK_GRAY))
                                .append(text(entry, NamedTextColor.WHITE))
                                .append(text(" " + status, player != null ? NamedTextColor.GREEN : NamedTextColor.RED))
                                .build()
                        );
                    }
                }
            }

            sender.sendMessage(Component.empty());
            sender.sendMessage(text()
                    .append(text("Online: ", NamedTextColor.GRAY))
                    .append(text(String.valueOf(Bukkit.getOnlinePlayers().size()), NamedTextColor.WHITE))
                    .build()
            );
        }
        return true;
    }
}
