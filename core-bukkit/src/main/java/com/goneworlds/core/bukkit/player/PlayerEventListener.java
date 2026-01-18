package com.goneworlds.core.bukkit.player;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerPreLoginEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 11/4/25
 */

@Singleton
public class PlayerEventListener implements Listener {
    private final PlayerProfileFetcher playerProfileFetcher;
    private final PlayerProfileRepository playerProfileRepository;

    @Inject
    public PlayerEventListener(
            PlayerProfileFetcher playerProfileFetcher,
            PlayerProfileRepository playerProfileRepository
    ) {
        this.playerProfileFetcher = playerProfileFetcher;
        this.playerProfileRepository = playerProfileRepository;
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        this.playerProfileRepository.delete(event.getPlayer().getUniqueId());
    }

    @EventHandler
    public void onLogin(AsyncPlayerPreLoginEvent event) {
        UUID playerId = event.getUniqueId();
        this.playerProfileFetcher.fetchById(playerId)
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((playerProfile, throwable) -> {
                    if (throwable != null) {
                        event.kickMessage(text(
                                "An error occurred while loading your profile. Please try again later.",
                                NamedTextColor.RED
                        ));
                        event.setLoginResult(AsyncPlayerPreLoginEvent.Result.KICK_OTHER);
                        return;
                    }
                    this.playerProfileRepository.save(playerProfile);
                });
    }
}
