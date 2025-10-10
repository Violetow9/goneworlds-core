package com.goneworlds.agora.heroselection.leave;

import com.goneworlds.agora.common.player.LobbyPlayerBinding;
import com.goneworlds.agora.heroselection.HeroSelectionMessageSender;
import com.goneworlds.core.bukkit.api.menu.MenuService;
import com.goneworlds.core.bukkit.hotbar.Hotbar;
import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class LeaveEventListener implements Listener {
    private final MenuService menuService;
    private final HotbarService hotbarService;
    private final Hotbar hotbar;
    private final HeroSelectionMessageSender heroSelectionMessageSender;

    @Inject
    public LeaveEventListener(
            MenuService menuService,
            HotbarService hotbarService,
            @LobbyPlayerBinding Hotbar hotbar,
            HeroSelectionMessageSender heroSelectionMessageSender
    ) {
        this.menuService = menuService;
        this.hotbarService = hotbarService;
        this.hotbar = hotbar;
        this.heroSelectionMessageSender = heroSelectionMessageSender;
    }

    @EventHandler
    public void onHeroSelectionLeave(LeaveEvent event) {
        Player player = event.getPlayer();
        String memberName = event.getMemberName();

        this.menuService.closeMenu(player);
        this.hotbarService.giveHotbar(player, this.hotbar);

        this.heroSelectionMessageSender.sendMessage(
                player,
                new LeaveSuccessMessage(memberName)
        );
    }
}
