package com.goneworlds.core.daemon.phase.running.win;

import com.goneworlds.core.daemon.team.Team;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.title.Title;
import net.kyori.adventure.title.TitlePart;
import org.bukkit.Server;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.time.Duration;

/**
 * Created by Violetow9 on 24/05/2025
 */

public class MessageWinListener implements Listener {
    private final Server server;

    @Inject
    public MessageWinListener(Server server) {
        this.server = server;
    }

    @EventHandler
    public void onWin(WinEvent event) {
        Team winningTeam = event.getWinner();

        this.server.sendTitlePart(TitlePart.TIMES, Title.Times.times(
                Duration.ofMillis(1),
                Duration.ofSeconds(5),
                Duration.ofMillis(1)
        ));
        this.server.sendTitlePart(
                TitlePart.SUBTITLE,
                Component.text("Congratulations !", NamedTextColor.AQUA)
        );
        this.server.sendTitlePart(
                TitlePart.TITLE,
                winningTeam.name()
                        .append(Component.space())
                        .append(Component.text("WINS !", NamedTextColor.YELLOW))
        );
        this.server.sendMessage(
                winningTeam.name()
                        .append(Component.space())
                        .append(Component.text("is the winner !", NamedTextColor.YELLOW))
        );
    }
}
