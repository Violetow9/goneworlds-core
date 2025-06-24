package com.goneworlds.core.agora.lobbyselector;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.title.Title;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.time.Duration;

/**
 * Created by Violetow9 on 28/05/2025
 */

public class LobbySelectorJoinListener implements Listener {

    @EventHandler
    public void onJoin(LobbySelectorJoinEvent event) {
        Player player = event.getPlayer();
        LobbySelectorEntry entry = event.getEntry();
        LobbySelectorJoinResult result = event.getResult();

        switch (result) {
            case LOBBY_IS_FULL -> player.showTitle(Title.title(
                    Component.text("ERROR", NamedTextColor.RED, TextDecoration.BOLD),
                    Component.text("Lobby", NamedTextColor.RED)
                            .append(Component.space())
                            .append(Component.text(entry.getServerName(), NamedTextColor.GRAY))
                            .append(Component.space())
                            .append(Component.text("is full!", NamedTextColor.RED)),
                    Title.Times.times(
                            Duration.ofMillis(1),
                            Duration.ofSeconds(5),
                            Duration.ofMillis(1)
                    )));
            case LOBBY_NO_LONGER_EXISTS -> player.showTitle(Title.title(
                    Component.text("ERROR", NamedTextColor.RED, TextDecoration.BOLD),
                    Component.text("Lobby", NamedTextColor.RED)
                            .append(Component.space())
                            .append(Component.text(entry.getServerName(), NamedTextColor.GRAY))
                            .append(Component.space())
                            .append(Component.text("no longer exists!", NamedTextColor.RED)),
                    Title.Times.times(
                            Duration.ofMillis(1),
                            Duration.ofSeconds(5),
                            Duration.ofMillis(1)
                    )));
            case INTERNAL_ERROR -> player.showTitle(Title.title(
                    Component.text("ERROR", NamedTextColor.RED, TextDecoration.BOLD),
                    Component.text("Failed to join lobby", NamedTextColor.RED),
                    Title.Times.times(Duration.ofMillis(1), Duration.ofSeconds(5), Duration.ofMillis(1))
            ));
        }
    }
}
