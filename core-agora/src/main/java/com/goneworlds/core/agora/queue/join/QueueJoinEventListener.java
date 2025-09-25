package com.goneworlds.core.agora.queue.join;

import com.goneworlds.core.agora.hero.selection.HeroSelectionRepository;
import com.goneworlds.core.agora.player.LobbyPlayerBinding;
import com.goneworlds.core.agora.queue.QueueBinding;
import com.goneworlds.core.bukkit.api.menu.MenuService;
import com.goneworlds.core.bukkit.hotbar.Hotbar;
import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 1/9/25
 */

public class QueueJoinEventListener implements Listener {
    private final HotbarService hotbarService;
    private final MenuService menuService;
    private final HeroSelectionRepository heroSelectionRepository;
    private final Hotbar queueHotbar;
    private final Hotbar idleHotbar;

    @Inject
    public QueueJoinEventListener(
            HotbarService hotbarService,
            MenuService menuService,
            HeroSelectionRepository heroSelectionRepository,
            @QueueBinding Hotbar queueHotbar,
            @LobbyPlayerBinding Hotbar idleHotbar
    ) {
        this.hotbarService = hotbarService;
        this.menuService = menuService;
        this.heroSelectionRepository = heroSelectionRepository;
        this.queueHotbar = queueHotbar;
        this.idleHotbar = idleHotbar;
    }

    @EventHandler
    public void onQueueJoin(QueueJoinEvent event) {
        Player player = event.getPlayer();
        this.heroSelectionRepository.deleteByPlayerId(player.getUniqueId());
        this.menuService.closeMenu(player);

        switch (event.getResult()) {
            case SUCCESS -> {
                player.playSound(player, Sound.BLOCK_LEVER_CLICK, 0.5f, 1f);
                this.hotbarService.giveHotbar(player, this.queueHotbar);
            }
            case ONE_OR_MORE_PLAYERS_NO_HERO_SELECTION -> {
                player.sendMessage(Component.text("One or more players do not have a hero selection.", NamedTextColor.RED));
                this.hotbarService.giveHotbar(player, this.idleHotbar);
            }
            case TWO_OR_MORE_PLAYERS_SAME_HERO_SELECTION -> {
                player.sendMessage(Component.text("Two or more players have the same hero selection.", NamedTextColor.RED));
                this.hotbarService.giveHotbar(player, this.idleHotbar);
            }
            case INTERNAL_ERROR -> {
                player.sendMessage(Component.text("An internal error occurred.", NamedTextColor.RED));
                this.hotbarService.giveHotbar(player, this.idleHotbar);
            }
            default -> throw new IllegalStateException("Unexpected value: " + event.getResult());
        }
    }
}
