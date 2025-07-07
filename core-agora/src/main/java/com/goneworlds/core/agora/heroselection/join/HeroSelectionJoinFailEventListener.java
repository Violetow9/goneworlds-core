package com.goneworlds.core.agora.heroselection.join;

import com.goneworlds.core.bukkit.hotbar.HotbarAdapter;
import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.goneworlds.core.bukkit.menu.MenuService;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 7/1/25
 */

@RequiredArgsConstructor
public class HeroSelectionJoinFailEventListener implements Listener {
    private final MenuService menuService;
    private final HotbarService hotbarService;
    private final HotbarAdapter hotbarAdapter;

    @EventHandler
    public void onFail(HeroSelectionJoinFailEvent event) {
        Player player = event.getPlayer();
        switch (event.getReason()) {
            case PLAYER_NOT_GROUP_LEADER -> player.sendMessage(Component.text(
                    "You must be the group leader to join the hero selection.",
                    NamedTextColor.RED
            ));
            case INTERNAL_ERROR -> player.sendMessage(Component.text(
                    "An internal error occurred while trying to join the hero selection. Please try again later.",
                    NamedTextColor.RED
            ));
            default -> player.sendMessage(Component.text(
                    "An unknown error occurred while trying to join the hero selection.",
                    NamedTextColor.RED
            ));
        }

        this.menuService.closeMenu(player);
        this.hotbarService.openHotbar(player, this.hotbarAdapter);
    }
}
