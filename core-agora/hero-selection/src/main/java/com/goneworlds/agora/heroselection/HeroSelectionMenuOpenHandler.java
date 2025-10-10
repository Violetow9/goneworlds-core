package com.goneworlds.agora.heroselection;

import com.goneworlds.core.bukkit.api.menu.Menu;
import com.goneworlds.core.bukkit.api.menu.MenuButton;
import com.goneworlds.core.bukkit.api.menu.MenuOpenHandler;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

@RequiredArgsConstructor
public class HeroSelectionMenuOpenHandler implements MenuOpenHandler {
    private final HeroSelectionFiller heroSelectionFiller;
    private final HeroSelection heroSelection;

    @Override
    public void handleOpen(@NotNull Player player, @NotNull Menu menu) {
        for (HeroSelectionQueueEntry.Member member : this.heroSelection.queueEntry().members()) {
            menu.set(0, member.column(), MenuButton.of(() -> {
                ItemStack itemStack = new ItemStack(Material.PLAYER_HEAD);
                itemStack.editMeta(SkullMeta.class, skullMeta -> {
                    skullMeta.setPlayerProfile(player.getPlayerProfile());
                    skullMeta.displayName(Component.text(member.name(), NamedTextColor.GREEN));
                    skullMeta.addItemFlags(ItemFlag.values());
                });
                return itemStack;
            }));
        }

        this.heroSelectionFiller.fillHeroes(menu);
    }
}
