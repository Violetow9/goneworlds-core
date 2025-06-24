package com.goneworlds.core.agora.queue.leave;

import com.goneworlds.core.agora.player.LobbyPlayerJoinHotbarAdapter;
import com.goneworlds.core.agora.queue.QueueHotbarAdapter;
import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.goneworlds.core.bukkit.menu.MenuService;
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
    private final LobbyPlayerJoinHotbarAdapter lobbyPlayerJoinHotbarAdapter;
    private final QueueHotbarAdapter queueHotbarAdapter;

    @Inject
    public QueueLeaveEventListener(
            HotbarService hotbarService,
            MenuService menuService,
            LobbyPlayerJoinHotbarAdapter lobbyPlayerJoinHotbarAdapter,
            QueueHotbarAdapter queueHotbarAdapter
    ) {
        this.hotbarService = hotbarService;
        this.menuService = menuService;
        this.lobbyPlayerJoinHotbarAdapter = lobbyPlayerJoinHotbarAdapter;
        this.queueHotbarAdapter = queueHotbarAdapter;
    }

    @EventHandler
    public void onQueueLeave(QueueLeaveEvent event) {
        Player player = event.getPlayer();
        this.menuService.closeMenu(player);

        switch (event.getResult()) {
            case SUCCESS -> this.hotbarService.openHotbar(player, this.lobbyPlayerJoinHotbarAdapter);
            case INTERNAL_ERROR -> {
                player.sendMessage(Component.text("An error occurred while leaving the queue.", NamedTextColor.RED));
                this.hotbarService.openHotbar(player, this.queueHotbarAdapter);
            }
            default -> throw new IllegalStateException("Unexpected value: " + event.getResult());
        }
    }
}
