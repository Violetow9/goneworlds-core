package com.goneworlds.agora.queue.join;

import com.goneworlds.agora.queue.QueueBinding;
import com.goneworlds.agora.queue.QueueEntry;
import com.goneworlds.agora.queue.QueueMessageSender;
import com.goneworlds.agora.queue.QueueRepository;
import com.goneworlds.core.bukkit.hotbar.Hotbar;
import com.goneworlds.core.bukkit.hotbar.HotbarService;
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
    private final HotbarService hotbarService;
    private final QueueRepository queueRepository;
    private final QueueMessageSender queueMessageSender;
    private final Hotbar hotbar;

    @Inject
    public JoinEventListener(
            MenuService menuService,
            HotbarService hotbarService,
            QueueRepository queueRepository,
            QueueMessageSender queueMessageSender,
            @QueueBinding Hotbar hotbar
    ) {
        this.menuService = menuService;
        this.hotbarService = hotbarService;
        this.queueRepository = queueRepository;
        this.queueMessageSender = queueMessageSender;
        this.hotbar = hotbar;
    }

    @EventHandler
    public void onJoin(JoinEvent event) {
        Player player = event.getPlayer();
        QueueEntry entry = event.getEntry();

        this.queueRepository.add(player.getUniqueId());
        this.queueMessageSender.sendMessage(player, new SuccessJoinMessage(entry));
        this.menuService.closeMenu(player);
        this.hotbarService.giveHotbar(player, this.hotbar);
    }
}
