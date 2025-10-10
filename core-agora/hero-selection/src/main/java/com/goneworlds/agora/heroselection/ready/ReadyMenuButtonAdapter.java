package com.goneworlds.agora.heroselection.ready;

import com.goneworlds.core.bukkit.api.menu.MenuButtonClickContext;
import com.goneworlds.core.bukkit.api.menu.MenuButtonClickHandler;
import com.goneworlds.core.bukkit.api.menu.MenuButtonItemProvider;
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

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 10/10/25
 */

public class ReadyMenuButtonAdapter implements MenuButtonItemProvider, MenuButtonClickHandler {
    private final ReadyService readyService;

    @Inject
    public ReadyMenuButtonAdapter(ReadyService readyService) {
        this.readyService = readyService;
    }

    @Override
    public void onClick(@NotNull MenuButtonClickContext context) {
        this.readyService.joinQueue(context.player());
    }

    @Override
    public @NotNull ItemStack getItem(@NotNull Player player) {
        ItemStack itemStack = new ItemStack(Material.DIAMOND_SWORD);
        itemStack.editMeta(itemMeta -> {
            itemMeta.displayName(text(
                    "Join queue",
                    NamedTextColor.GREEN,
                    TextDecoration.BOLD)
            );
            itemMeta.lore(List.of(
                    text("Everyone is ready!", NamedTextColor.GREEN),
                    Component.empty(),
                    text("Click to join the matchmaking", NamedTextColor.YELLOW)
            ));
            itemMeta.addItemFlags(ItemFlag.values());
        });
        return itemStack;
    }
}
