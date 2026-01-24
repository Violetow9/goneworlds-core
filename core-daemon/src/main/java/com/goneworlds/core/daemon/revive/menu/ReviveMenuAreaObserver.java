package com.goneworlds.core.daemon.revive.menu;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.goneworlds.core.daemon.revive.area.ReviveAreaObserver;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

@Singleton
public class ReviveMenuAreaObserver implements ReviveAreaObserver {
    private final PlayerAdapter playerAdapter;
    private final ReviveMenuService reviveMenuService;

    @Inject
    public ReviveMenuAreaObserver(
            PlayerAdapter playerAdapter,
            ReviveMenuService reviveMenuService
    ) {
        this.playerAdapter = playerAdapter;
        this.reviveMenuService = reviveMenuService;
    }

    @Override
    public void onEnter(@NotNull ReviveArea area, @NotNull GamePlayer gamePlayer) {
        // Menu is now opened via entity interaction, not on area enter
    }

    @Override
    public void onLeave(@NotNull ReviveArea area, @NotNull GamePlayer gamePlayer) {
        Player player = this.playerAdapter.fromUuid(gamePlayer.id()).orElse(null);
        if (player != null) {
            this.reviveMenuService.closeMenu(player);
        }
    }
}
