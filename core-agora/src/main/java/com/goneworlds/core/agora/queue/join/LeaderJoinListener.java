package com.goneworlds.core.agora.queue.join;

import com.goneworlds.core.agora.queue.QueueMessageSender;
import com.goneworlds.core.agora.queue.QueueRepository;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 10/7/25
 */

public class LeaderJoinListener implements Listener {
    private final MenuService menuService;
    private final QueueRepository queueRepository;
    private final QueueMessageSender queueMessageSender;
    private final SuccessJoinMessage successJoinMessage;

    @Inject
    public LeaderJoinListener(
            MenuService menuService,
            QueueRepository queueRepository,
            QueueMessageSender queueMessageSender,
            SuccessJoinMessage successJoinMessage
    ) {
        this.menuService = menuService;
        this.queueRepository = queueRepository;
        this.queueMessageSender = queueMessageSender;
        this.successJoinMessage = successJoinMessage;
    }

    @EventHandler
    public void onJoined(LeaderJoinEvent event) {
        Player player = event.getPlayer();

        this.queueRepository.add(player.getUniqueId());
        this.queueMessageSender.sendMessage(player, this.successJoinMessage);
        this.menuService.closeMenu(player);
    }
}
