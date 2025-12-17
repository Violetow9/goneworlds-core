package com.goneworlds.agora.heroselection.ready;

import com.goneworlds.core.bukkit.menu.MenuButtonClickContext;
import com.goneworlds.core.bukkit.menu.MenuButtonClickHandler;
import com.goneworlds.core.bukkit.menu.MenuButtonItemProvider;
import com.google.inject.Inject;
import com.google.inject.Singleton;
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

@Singleton
public class ReadyMenuButtonAdapter implements MenuButtonItemProvider, MenuButtonClickHandler {
    private final ReadyService readyService;
    private final ItemStack item;

    @Inject
    public ReadyMenuButtonAdapter(ReadyService readyService) {
        this.readyService = readyService;
        this.item = ItemStack.of(Material.DIAMOND_SWORD);
        this.item.editMeta(itemMeta -> {
            itemMeta.customName(text(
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
    }

    @Override
    public void onClick(@NotNull MenuButtonClickContext context) {
        this.readyService.joinQueue(context.player());
    }

    @Override
    public @NotNull ItemStack getItem(@NotNull Player player) {
        return this.item.clone();
    }
}
