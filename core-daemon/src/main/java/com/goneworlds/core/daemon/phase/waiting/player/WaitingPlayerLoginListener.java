package com.goneworlds.core.daemon.phase.waiting.player;

import com.goneworlds.core.daemon.team.TeamService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerPreLoginEvent;

/**
 * Created by Violetow9 on 4/29/25
 */

@Singleton
public class WaitingPlayerLoginListener implements Listener {
    private final TeamService teamService;

    @Inject
    public WaitingPlayerLoginListener(TeamService teamService) {
        this.teamService = teamService;
    }

    @EventHandler
    public void onPreLogin(AsyncPlayerPreLoginEvent event) {
        boolean isAllowed = this.teamService.getTeams().toList().stream()
                .anyMatch(team -> team.players().contains(event.getUniqueId()));

        if (!isAllowed) {
            event.disallow(
                    AsyncPlayerPreLoginEvent.Result.KICK_OTHER,
                    Component.text("You are not allowed to join this game.")
                            .color(NamedTextColor.RED)
            );
        }
    }
}
