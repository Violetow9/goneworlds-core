package com.goneworlds.core.agora.heroselection.leave;

import com.goneworlds.core.agora.player.LobbyPlayerBinding;
import com.goneworlds.core.agora.queue.QueueMessageSender;
import com.goneworlds.core.bukkit.hotbar.Hotbar;
import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class HeroSelectionLeaveEventListener implements Listener {
    private final MenuService menuService;
    private final HotbarService hotbarService;
    private final Hotbar hotbar;
    private final QueueMessageSender queueMessageSender;

    @Inject
    public HeroSelectionLeaveEventListener(
            MenuService menuService,
            HotbarService hotbarService,
            @LobbyPlayerBinding Hotbar hotbar,
            QueueMessageSender queueMessageSender
    ) {
        this.menuService = menuService;
        this.hotbarService = hotbarService;
        this.hotbar = hotbar;
        this.queueMessageSender = queueMessageSender;
    }

    @EventHandler
    public void onHeroSelectionLeave(HeroSelectionLeaveEvent event) {
        Player player = event.getPlayer();
        String memberName = event.getMemberName();

        this.menuService.closeMenu(player);
        this.hotbarService.giveHotbar(player, this.hotbar);

        if (player.getName().equalsIgnoreCase(memberName)) {
            this.queueMessageSender.sendMessage(
                    player,
                    Component.text("You have left the hero selection.", NamedTextColor.RED)
            );
            return;
        }

        this.queueMessageSender.sendMessage(
                player,
                Component.text(memberName, NamedTextColor.GRAY)
                        .appendSpace()
                        .append(Component.text("has left the hero selection.", NamedTextColor.RED))
        );
    }
}
