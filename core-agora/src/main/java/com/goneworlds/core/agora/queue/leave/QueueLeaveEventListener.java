package com.goneworlds.core.agora.queue.leave;

import com.goneworlds.core.agora.player.LobbyPlayerBinding;
import com.goneworlds.core.agora.queue.QueueBinding;
import com.goneworlds.core.bukkit.api.menu.MenuService;
import com.goneworlds.core.bukkit.hotbar.Hotbar;
import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 1/9/25
 */

public class QueueLeaveEventListener implements Listener {
    private final HotbarService hotbarService;
    private final MenuService menuService;
    private final Hotbar idleHotbar;
    private final Hotbar queueHotbar;

    @Inject
    public QueueLeaveEventListener(
            HotbarService hotbarService,
            MenuService menuService,
            @LobbyPlayerBinding Hotbar idleHotbar,
            @QueueBinding Hotbar queueHotbar
    ) {
        this.hotbarService = hotbarService;
        this.menuService = menuService;
        this.idleHotbar = idleHotbar;
        this.queueHotbar = queueHotbar;
    }

    @EventHandler
    public void onQueueLeave(QueueLeaveEvent event) {
        Player player = event.getPlayer();
        this.menuService.closeMenu(player);

        switch (event.getResult()) {
            case SUCCESS -> this.hotbarService.giveHotbar(player, this.idleHotbar);
            case INTERNAL_ERROR -> {
                player.sendMessage(Component.text("An error occurred while leaving the queue.", NamedTextColor.RED));
                this.hotbarService.giveHotbar(player, this.queueHotbar);
            }
            default -> throw new IllegalStateException("Unexpected value: " + event.getResult());
        }
    }
}
