package com.goneworlds.core.agora.hero.selection.allow;

import com.goneworlds.core.agora.hero.selection.HeroSelection;
import com.goneworlds.core.agora.hero.selection.HeroSelectionRepository;
import com.goneworlds.core.agora.queue.join.QueueJoinService;
import com.goneworlds.core.bukkit.menu.MenuButton;
import com.goneworlds.core.bukkit.menu.MenuEntry;
import com.goneworlds.core.bukkit.menu.MenuService;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 1/9/25
 */

public class AllowLeaderToQueueService {
    private final MenuService menuService;
    private final QueueJoinService queueJoinService;
    private final HeroSelectionRepository heroSelectionRepository;

    @Inject
    public AllowLeaderToQueueService(
            MenuService menuService,
            QueueJoinService queueJoinService,
            HeroSelectionRepository heroSelectionRepository
    ) {
        this.menuService = menuService;
        this.queueJoinService = queueJoinService;
        this.heroSelectionRepository = heroSelectionRepository;
    }

    public void allowLeaderToQueue(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        MenuEntry menuEntry = this.menuService.getMenuEntry(player.getUniqueId()).orElseThrow();
        HeroSelection heroSelection = this.heroSelectionRepository.getByPlayerId(player.getUniqueId()).orElseThrow();
        Preconditions.checkArgument(heroSelection.isLeader());

        menuEntry.menu().set(5, 8, MenuButton.of(() -> {
            ItemStack itemStack = new ItemStack(Material.DIAMOND_SWORD);
            itemStack.editMeta(itemMeta -> {
                itemMeta.displayName(Component.text(
                        "Join queue",
                        NamedTextColor.GREEN,
                        TextDecoration.BOLD)
                );
                itemMeta.lore(List.of(
                        Component.empty(),
                        Component.text("Click to join matchmaking", NamedTextColor.GREEN)
                ));
                itemMeta.addItemFlags(ItemFlag.values());
            });
            return itemStack;
        }, context -> {
            this.heroSelectionRepository.deleteByPlayerId(player.getUniqueId());
            this.menuService.closeMenu(player);
            this.queueJoinService.playerJoinQueue(player);
        }));
    }
}
