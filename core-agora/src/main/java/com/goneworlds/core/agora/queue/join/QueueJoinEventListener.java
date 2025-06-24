package com.goneworlds.core.agora.queue.join;

import com.goneworlds.core.agora.hero.selection.HeroSelectionRepository;
import com.goneworlds.core.agora.player.LobbyPlayerJoinHotbarAdapter;
import com.goneworlds.core.agora.queue.QueueHotbarAdapter;
import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.goneworlds.core.bukkit.menu.MenuService;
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
    private final QueueHotbarAdapter queueHotbarAdapter;
    private final LobbyPlayerJoinHotbarAdapter lobbyPlayerJoinHotbarAdapter;

    @Inject
    public QueueJoinEventListener(
            HotbarService hotbarService,
            MenuService menuService,
            HeroSelectionRepository heroSelectionRepository,
            QueueHotbarAdapter queueHotbarAdapter,
            LobbyPlayerJoinHotbarAdapter lobbyPlayerJoinHotbarAdapter
    ) {
        this.hotbarService = hotbarService;
        this.menuService = menuService;
        this.heroSelectionRepository = heroSelectionRepository;
        this.queueHotbarAdapter = queueHotbarAdapter;
        this.lobbyPlayerJoinHotbarAdapter = lobbyPlayerJoinHotbarAdapter;
    }

    @EventHandler
    public void onQueueJoin(QueueJoinEvent event) {
        Player player = event.getPlayer();
        this.heroSelectionRepository.deleteByPlayerId(player.getUniqueId());
        this.menuService.closeMenu(player);

        switch (event.getResult()) {
            case SUCCESS -> {
                player.playSound(player, Sound.BLOCK_LEVER_CLICK, 0.5f, 1f);
                this.hotbarService.openHotbar(player, this.queueHotbarAdapter);
            }
            case ONE_OR_MORE_PLAYERS_NO_HERO_SELECTION -> {
                player.sendMessage(Component.text("One or more players do not have a hero selection.", NamedTextColor.RED));
                this.hotbarService.openHotbar(player, this.lobbyPlayerJoinHotbarAdapter);
            }
            case TWO_OR_MORE_PLAYERS_SAME_HERO_SELECTION -> {
                player.sendMessage(Component.text("Two or more players have the same hero selection.", NamedTextColor.RED));
                this.hotbarService.openHotbar(player, this.lobbyPlayerJoinHotbarAdapter);
            }
            case INTERNAL_ERROR -> {
                player.sendMessage(Component.text("An internal error occurred.", NamedTextColor.RED));
                this.hotbarService.openHotbar(player, this.lobbyPlayerJoinHotbarAdapter);
            }
            default -> throw new IllegalStateException("Unexpected value: " + event.getResult());
        }
    }
}
