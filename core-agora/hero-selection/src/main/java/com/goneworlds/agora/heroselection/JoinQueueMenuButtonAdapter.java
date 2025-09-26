package com.goneworlds.agora.heroselection;

import com.goneworlds.core.bukkit.api.menu.MenuButtonClickContext;
import com.goneworlds.core.bukkit.api.menu.MenuButtonClickHandler;
import com.goneworlds.core.bukkit.api.menu.MenuButtonItemProvider;
import com.goneworlds.core.bukkit.api.menu.MenuService;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Violetow9 on 28/06/2025
 */

@RequiredArgsConstructor
public class JoinQueueMenuButtonAdapter implements MenuButtonItemProvider, MenuButtonClickHandler {
    private final MenuService menuService;
    private final QueueJoinService queueJoinService;
    private final HeroSelectionRepository heroSelectionRepository;
    private final HeroSelectionQueueEntry heroSelectionQueueEntry;

    @Override
    public @NotNull ItemStack getItem(@NotNull Player player) {
        ItemStack itemStack = new ItemStack(Material.DIAMOND_SWORD);
        itemStack.editMeta(itemMeta -> {
            itemMeta.displayName(Component.text(
                    "Join queue",
                    NamedTextColor.GREEN,
                    TextDecoration.BOLD)
            );
            List<Component> lore = new ArrayList<>();
            if (this.heroSelectionQueueEntry.isEveryoneReady()) {
                lore.add(Component.text("Everyone is ready!", NamedTextColor.GREEN));
                lore.add(Component.empty());
                lore.add(Component.text("Click to join the matchmaking", NamedTextColor.YELLOW));
            } else {
                lore.add(Component.text("Waiting for other players...", NamedTextColor.YELLOW));
            }
            itemMeta.lore(lore);
            itemMeta.addItemFlags(ItemFlag.values());
        });
        return itemStack;
    }

    @Override
    public void onClick(@NotNull MenuButtonClickContext context) {
        if (!this.heroSelectionQueueEntry.isEveryoneReady()) {
            return;
        }

        this.heroSelectionRepository.deleteByPlayerId(context.player().getUniqueId());
        this.menuService.closeMenu(context.player());
        this.queueJoinService.playerJoinQueue(context.player());
    }
}
