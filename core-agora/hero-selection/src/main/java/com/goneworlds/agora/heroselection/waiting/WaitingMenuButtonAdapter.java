package com.goneworlds.agora.heroselection.waiting;

import com.goneworlds.agora.heroselection.HeroSelectionMessageSender;
import com.goneworlds.core.bukkit.api.menu.MenuButtonClickContext;
import com.goneworlds.core.bukkit.api.menu.MenuButtonClickHandler;
import com.goneworlds.core.bukkit.api.menu.MenuButtonItemProvider;
import com.google.inject.Inject;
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

public class WaitingMenuButtonAdapter implements MenuButtonItemProvider, MenuButtonClickHandler {
    private final HeroSelectionMessageSender heroSelectionMessageSender;
    private final WaitingMessage waitingMessage;

    @Inject
    public WaitingMenuButtonAdapter(
            HeroSelectionMessageSender heroSelectionMessageSender,
            WaitingMessage waitingMessage
    ) {
        this.heroSelectionMessageSender = heroSelectionMessageSender;
        this.waitingMessage = waitingMessage;
    }

    @Override
    public void onClick(@NotNull MenuButtonClickContext context) {
        this.heroSelectionMessageSender.sendMessage(
                context.player(),
                this.waitingMessage
        );
    }

    @Override
    public @NotNull ItemStack getItem(@NotNull Player player) {
        ItemStack itemStack = new ItemStack(Material.GOLDEN_SWORD);
        itemStack.editMeta(itemMeta -> {
            itemMeta.displayName(text(
                    "Waiting for players to be ready...",
                    NamedTextColor.GREEN,
                    TextDecoration.BOLD)
            );
            itemMeta.addItemFlags(ItemFlag.values());
        });
        return itemStack;
    }
}
