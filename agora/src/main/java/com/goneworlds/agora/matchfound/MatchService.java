package com.goneworlds.agora.matchfound;

import com.goneworlds.agora.player.LobbyPlayerBinding;
import com.goneworlds.core.bukkit.hotbar.Hotbar;
import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.title.Title;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.time.Duration;
import java.util.UUID;

/**
 * Created by Violetow9 on 09/01/2025
 */

@Singleton
public class MatchService {
    private final PlayerAdapter playerAdapter;
    private final HotbarService hotbarService;
    private final Hotbar hotbar;
    private final MenuService menuService;

    @Inject
    public MatchService(
            PlayerAdapter playerAdapter,
            HotbarService hotbarService,
            @LobbyPlayerBinding Hotbar hotbar,
            MenuService menuService
    ) {
        this.playerAdapter = playerAdapter;
        this.hotbarService = hotbarService;
        this.hotbar = hotbar;
        this.menuService = menuService;
    }

    public void playerFoundMatch(@NotNull UUID playerId) {
        Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
        player.showTitle(Title.title(
                Component.text("MATCH FOUND!", NamedTextColor.GOLD, TextDecoration.BOLD),
                Component.text("Joining the server...", NamedTextColor.YELLOW),
                Title.Times.times(
                        Duration.ofMillis(1),
                        Duration.ofSeconds(10),
                        Duration.ofMillis(1)
                ))
        );
        player.playSound(player, Sound.ENTITY_CREEPER_PRIMED, 1.0f, 0.5f);
        this.menuService.closeMenu(player);
        this.hotbarService.removeHotbar(player);
    }

    public void matchFoundExpire(@NotNull UUID playerId) {
        Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
        player.showTitle(Title.title(
                Component.text("MATCH EXPIRED!", NamedTextColor.RED, TextDecoration.BOLD),
                Component.text("The game is no longer available!", NamedTextColor.RED),
                Title.Times.times(
                        Duration.ofMillis(1),
                        Duration.ofSeconds(3),
                        Duration.ofMillis(1)
                ))
        );
        this.menuService.closeMenu(player);
        this.hotbarService.giveHotbar(player, this.hotbar);
    }
}
