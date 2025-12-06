package com.goneworlds.agora.queue.join;

import com.goneworlds.agora.queue.QueueMessageSender;
import com.goneworlds.agora.queue.QueueRepository;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 06/12/2025
 */

public class JoinEventListener implements Listener {
    private final MenuService menuService;
    private final QueueRepository queueRepository;
    private final QueueMessageSender queueMessageSender;

    @Inject
    public JoinEventListener(
            MenuService menuService,
            QueueRepository queueRepository,
            QueueMessageSender queueMessageSender
    ) {
        this.menuService = menuService;
        this.queueRepository = queueRepository;
        this.queueMessageSender = queueMessageSender;
    }

    @EventHandler
    public void onJoin(JoinEvent event) {
        Player player = event.getPlayer();
        
        this.queueRepository.add(player.getUniqueId());
        this.queueMessageSender.sendMessage(player, new SuccessJoinMessage());
        this.menuService.closeMenu(player);
    }
}
