package com.goneworlds.agora.heroselection.waiting;

import com.goneworlds.agora.heroselection.HeroSelectionMessageSender;
import com.goneworlds.core.bukkit.menu.MenuButtonClickContext;
import com.goneworlds.core.bukkit.menu.MenuButtonClickHandler;
import com.goneworlds.core.bukkit.menu.MenuButtonItemProvider;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 10/10/25
 */

@Singleton
public class WaitingMenuButtonAdapter implements MenuButtonItemProvider, MenuButtonClickHandler {
    private final HeroSelectionMessageSender heroSelectionMessageSender;
    private final WaitingMessage waitingMessage;
    private final ItemStack item;

    @Inject
    public WaitingMenuButtonAdapter(
            HeroSelectionMessageSender heroSelectionMessageSender,
            WaitingMessage waitingMessage
    ) {
        this.heroSelectionMessageSender = heroSelectionMessageSender;
        this.waitingMessage = waitingMessage;
        this.item = ItemStack.of(Material.GOLDEN_SWORD);
        this.item.editMeta(itemMeta -> {
            itemMeta.customName(text(
                    "Waiting for players to be ready...",
                    NamedTextColor.GREEN,
                    TextDecoration.BOLD)
            );
            itemMeta.addItemFlags(ItemFlag.values());
        });
    }

    @Override
    public @NotNull ItemStack getItem(@NotNull Player player) {
        return this.item.clone();
    }

    @Override
    public void onClick(@NotNull MenuButtonClickContext context) {
        this.heroSelectionMessageSender.sendMessage(context.player(), this.waitingMessage);
    }
}
