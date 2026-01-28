package com.goneworlds.agora.heroselection.select;

import com.goneworlds.agora.hero.Hero;
import com.goneworlds.core.bukkit.menu.MenuButton;
import com.goneworlds.core.bukkit.menu.MenuButtonClickContext;
import com.goneworlds.core.bukkit.menu.MenuButtonClickHandler;
import com.goneworlds.core.bukkit.menu.MenuButtonItemProvider;
import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 08/01/2025
 */

@Singleton
public class SelectMenuButtonAdapter implements MenuButtonItemProvider, MenuButtonClickHandler {
    private final SelectService selectService;
    private final Hero hero;
    private final ItemStack item;

    public SelectMenuButtonAdapter(SelectService selectService, Hero hero) {
        this.selectService = selectService;
        this.hero = hero;
        this.item = this.hero.icon().clone();
        this.item.editMeta(meta -> meta.lore(List.of(
                Component.empty(),
                text("Left-click to select", NamedTextColor.WHITE)
                        .appendSpace()
                        .append(text(this.hero.name(), NamedTextColor.GOLD)),
                text("Right-click to view details", NamedTextColor.WHITE)
        )));
    }

    @Override
    public @NotNull ItemStack getItem(@NotNull Player player) {
        return this.item.clone();
    }

    @Override
    public void onClick(@NotNull MenuButtonClickContext context) {
        switch (context.click().clickType()) {
            case LEFT -> this.selectService.select(
                    context.player(),
                    this.hero
            );
            case RIGHT -> {
                context.menu().removeRectangle(54, 89);
                context.menu().set(67, MenuButton.of(this.hero.icon()));
            }
            default -> {
                break;
            }
        }
    }
}
