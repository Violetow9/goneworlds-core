package com.goneworlds.agora.queue.leave;

import com.goneworlds.agora.common.player.LobbyPlayerBinding;
import com.goneworlds.agora.queue.QueueMessageSender;
import com.goneworlds.core.bukkit.api.menu.MenuService;
import com.goneworlds.core.bukkit.hotbar.Hotbar;
import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 10/10/25
 */

public class MemberLeaveListener implements Listener {
    private final HotbarService hotbarService;
    private final MenuService menuService;
    private final QueueMessageSender queueMessageSender;
    private final Hotbar hotbar;

    @Inject
    public MemberLeaveListener(
            HotbarService hotbarService,
            MenuService menuService,
            QueueMessageSender queueMessageSender,
            @LobbyPlayerBinding Hotbar hotbar
    ) {
        this.hotbarService = hotbarService;
        this.menuService = menuService;
        this.queueMessageSender = queueMessageSender;
        this.hotbar = hotbar;
    }

    @EventHandler
    public void onMemberLeave(MemberLeaveEvent event) {
        Player player = event.getPlayer();
        String memberName = event.getMemberName();

        this.queueMessageSender.sendMessage(
                player,
                new SuccessLeaveMessage(memberName)
        );

        this.menuService.closeMenu(player);
        this.hotbarService.giveHotbar(player, this.hotbar);
    }
}
