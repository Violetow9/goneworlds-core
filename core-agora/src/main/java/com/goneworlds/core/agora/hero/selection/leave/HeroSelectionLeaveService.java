package com.goneworlds.core.agora.hero.selection.leave;

import com.goneworlds.core.agora.hero.selection.HeroSelectionRepository;
import com.goneworlds.core.agora.player.LobbyPlayerJoinHotbarAdapter;
import com.goneworlds.core.agora.queue.QueueMessageSender;
import com.goneworlds.core.bukkit.hotbar.HotbarService;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class HeroSelectionLeaveService {
    private final Plugin plugin;
    private final HotbarService hotbarService;
    private final MenuService menuService;
    private final LobbyPlayerJoinHotbarAdapter lobbyPlayerJoinHotbarAdapter;
    private final QueueMessageSender queueMessageSender;
    private final HeroSelectionRepository heroSelectionRepository;

    @Inject
    public HeroSelectionLeaveService(
            Plugin plugin,
            HotbarService hotbarService,
            MenuService menuService,
            LobbyPlayerJoinHotbarAdapter lobbyPlayerJoinHotbarAdapter,
            QueueMessageSender queueMessageSender,
            HeroSelectionRepository heroSelectionRepository
    ) {
        this.plugin = plugin;
        this.hotbarService = hotbarService;
        this.menuService = menuService;
        this.lobbyPlayerJoinHotbarAdapter = lobbyPlayerJoinHotbarAdapter;
        this.queueMessageSender = queueMessageSender;
        this.heroSelectionRepository = heroSelectionRepository;
    }

    public void leaveHeroSelection(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        this.heroSelectionRepository.deleteByPlayerId(player.getUniqueId());
        this.menuService.closeMenu(player);
        this.hotbarService.openHotbar(player, this.lobbyPlayerJoinHotbarAdapter);

        this.plugin.getServer().getPluginManager().callEvent(new HeroSelectionLeaveEvent(player));
    }

    public void groupMemberLeaveHeroSelection(@NotNull Player player, @NotNull String memberName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(memberName);
        Preconditions.checkArgument(player.isConnected());

        this.heroSelectionRepository.deleteByPlayerId(player.getUniqueId());
        this.menuService.closeMenu(player);
        this.hotbarService.openHotbar(player, this.lobbyPlayerJoinHotbarAdapter);
        this.queueMessageSender.sendMessage(
                player,
                Component.text(memberName, NamedTextColor.GRAY)
                        .appendSpace()
                        .append(Component.text("has left the hero selection.", NamedTextColor.RED))
        );
    }
}
