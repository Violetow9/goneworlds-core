package com.goneworlds.core.daemon.win;

import com.goneworlds.core.daemon.team.Team;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.title.Title;
import org.bukkit.Server;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.time.Duration;

/**
 * Created by Violetow9 on 24/05/2025
 */

@Singleton
public class MessageWinListener implements Listener {
    private final Server server;

    @Inject
    public MessageWinListener(Server server) {
        this.server = server;
    }

    @EventHandler
    public void onWin(WinEvent event) {
        Team winningTeam = event.getWinner();

        this.server.showTitle(Title.title(
                winningTeam.name()
                        .appendSpace()
                        .append(Component.text("WINS !", NamedTextColor.YELLOW)),
                Component.text("Congratulations !", NamedTextColor.AQUA),
                Title.Times.times(
                        Duration.ofMillis(1),
                        Duration.ofSeconds(5),
                        Duration.ofMillis(1)
                ))
        );
        this.server.sendMessage(
                winningTeam.name()
                        .appendSpace()
                        .append(Component.text("is the winner !", NamedTextColor.YELLOW))
        );
    }
}
