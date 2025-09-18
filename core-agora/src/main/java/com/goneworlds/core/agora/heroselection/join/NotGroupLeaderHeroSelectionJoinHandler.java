package com.goneworlds.core.agora.heroselection.join;

import com.goneworlds.core.bukkit.menu.MenuService;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/5/25
 */

public class NotGroupLeaderHeroSelectionJoinHandler implements HeroSelectionJoinHandler {
    private final MenuService menuService;

    @Inject
    public NotGroupLeaderHeroSelectionJoinHandler(MenuService menuService) {
        this.menuService = menuService;
    }

    @Override
    public void joinHeroSelection(@NotNull Player player) {
        player.sendMessage(Component.text(
                "You must be the group leader to join the hero selection.",
                NamedTextColor.RED
        ));
        this.menuService.closeMenu(player);
    }
}
