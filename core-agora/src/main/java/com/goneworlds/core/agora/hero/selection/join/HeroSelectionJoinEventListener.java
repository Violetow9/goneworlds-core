package com.goneworlds.core.agora.hero.selection.join;

import com.goneworlds.core.agora.player.LobbyPlayerJoinHotbarAdapter;
import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class HeroSelectionJoinEventListener implements Listener {
    private final HotbarService hotbarService;
    private final LobbyPlayerJoinHotbarAdapter lobbyPlayerJoinHotbarAdapter;

    @Inject
    public HeroSelectionJoinEventListener(HotbarService hotbarService,
                                          LobbyPlayerJoinHotbarAdapter lobbyPlayerJoinHotbarAdapter) {
        this.hotbarService = hotbarService;
        this.lobbyPlayerJoinHotbarAdapter = lobbyPlayerJoinHotbarAdapter;
    }

    @EventHandler
    public void onHeroSelectionJoin(HeroSelectionJoinEvent event) {
        Player player = event.getPlayer();

        switch (event.getResult()) {
            case PLAYER_NOT_GROUP_LEADER -> {
                player.sendActionBar(Component.text("You must be the group leader to join the hero selection.", NamedTextColor.RED));
                this.hotbarService.openHotbar(player, this.lobbyPlayerJoinHotbarAdapter);
            }
            case INTERNAL_ERROR -> {
                player.sendActionBar(Component.text("An error occurred while joining the hero selection.", NamedTextColor.RED));
                this.hotbarService.openHotbar(player, this.lobbyPlayerJoinHotbarAdapter);
            }
        }
    }
}
