package com.goneworlds.core.agora.hero.selection;

import com.goneworlds.core.agora.hero.Hero;
import com.goneworlds.core.agora.hero.HeroService;
import com.goneworlds.core.agora.hero.selection.leave.HeroSelectionLeaveButton;
import com.goneworlds.core.agora.hero.selection.leave.HeroSelectionLeaveService;
import com.goneworlds.core.agora.hero.selection.select.SelectHeroButtonAdapter;
import com.goneworlds.core.agora.hero.selection.select.SelectHeroService;
import com.goneworlds.core.bukkit.menu.Menu;
import com.goneworlds.core.bukkit.menu.MenuAdapter;
import com.goneworlds.core.bukkit.menu.MenuButton;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

@RequiredArgsConstructor
public class HeroSelectionMenuAdapter implements MenuAdapter {
    private final HeroService heroService;
    private final HeroSelectionLeaveService heroSelectionLeaveService;
    private final SelectHeroService selectHeroService;
    private final HeroSelection heroSelection;

    @Override
    public @NotNull Component getTitle(@NotNull Player player) {
        return Component.text("Hero selection", NamedTextColor.GOLD);
    }

    @Override
    public void onClose(@NotNull Player player) {
        this.heroSelectionLeaveService.leaveHeroSelection(player);
    }

    @Override
    public void onOpen(@NotNull Player player, @NotNull Menu menu) {
        menu.set(8, new HeroSelectionLeaveButton());

        for (HeroSelectionQueueEntryMember member : this.heroSelection.queueEntry().members().values()) {
            menu.set(member.row(), 0, MenuButton.of(() -> {
                ItemStack itemStack = new ItemStack(Material.PLAYER_HEAD);
                ItemMeta itemMeta = itemStack.getItemMeta();
                itemMeta.displayName(Component.text(member.name(), NamedTextColor.WHITE));
                itemStack.setItemMeta(itemMeta);
                return itemStack;
            }));
            menu.set(member.row(), 4, MenuButton.of(() -> {
                ItemStack itemStack = new ItemStack(Material.RED_CONCRETE);
                ItemMeta itemMeta = itemStack.getItemMeta();
                itemMeta.displayName(Component.text("Hero selection empty (2 required)", NamedTextColor.RED));
                itemStack.setItemMeta(itemMeta);
                return itemStack;
            }));
        }

        int heroStartingSlot = 54;
        for (Hero hero : this.heroService.getAllHeroes()) {
            menu.set(heroStartingSlot++, MenuButton.of(
                    hero::icon,
                    context -> menu.set(24, new SelectHeroButtonAdapter(
                            this.selectHeroService,
                            this.heroSelection,
                            hero
                    )))
            );
        }
    }
}
