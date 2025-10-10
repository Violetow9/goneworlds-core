package com.goneworlds.agora.heroselection.select;

import com.goneworlds.agora.hero.Hero;
import com.goneworlds.core.bukkit.api.menu.MenuButton;
import com.goneworlds.core.bukkit.api.menu.MenuButtonClickContext;
import com.goneworlds.core.bukkit.api.menu.MenuButtonClickHandler;
import com.goneworlds.core.bukkit.api.menu.MenuButtonItemProvider;
import lombok.RequiredArgsConstructor;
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

@RequiredArgsConstructor
public class SelectMenuButtonAdapter implements MenuButtonItemProvider, MenuButtonClickHandler {
    private final SelectService selectService;
    private final Hero hero;

    @Override
    public @NotNull ItemStack getItem(@NotNull Player player) {
        ItemStack itemStack = this.hero.icon().clone();
        itemStack.editMeta(meta -> meta.lore(List.of(
                Component.empty(),
                text("Left-click to select", NamedTextColor.WHITE)
                        .appendSpace()
                        .append(text(this.hero.name(), NamedTextColor.GOLD)),
                text("Right-click to view details", NamedTextColor.WHITE)
        )));
        return itemStack;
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
