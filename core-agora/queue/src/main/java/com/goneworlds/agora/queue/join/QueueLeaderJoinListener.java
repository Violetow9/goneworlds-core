package com.goneworlds.agora.queue.join;

import com.goneworlds.agora.queue.QueueMessageSender;
import com.goneworlds.core.bukkit.api.menu.MenuService;
import com.google.inject.Inject;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 10/7/25
 */

public class QueueLeaderJoinListener implements Listener {
    private final MenuService menuService;
    private final QueueMessageSender queueMessageSender;

    @Inject
    public QueueLeaderJoinListener(
            MenuService menuService,
            QueueMessageSender queueMessageSender
    ) {
        this.menuService = menuService;
        this.queueMessageSender = queueMessageSender;
    }

    @EventHandler
    public void onJoined(QueueLeaderJoinEvent event) {
        Player player = event.getPlayer();
        String leaderName = event.getLeaderName();

        this.queueMessageSender.sendMessage(
                player,
                text(leaderName, NamedTextColor.GREEN)
                        .appendSpace()
                        .append(text("joined", NamedTextColor.GREEN))
                        .appendSpace()
                        .append(text("the queue!", NamedTextColor.WHITE))
        );

        this.heroSelectionRepository.deleteByPlayerId(player.getUniqueId());
        this.menuService.closeMenu(player);
    }
}
