package com.goneworlds.core.agora.hero.selection.select.secondary;

import com.goneworlds.core.agora.hero.Hero;
import com.goneworlds.core.agora.hero.selection.HeroSelection;
import com.goneworlds.core.agora.hero.selection.HeroSelectionQueueEntryMember;
import com.goneworlds.core.bukkit.menu.MenuButtonAdapter;
import com.goneworlds.core.bukkit.menu.MenuButtonClickContext;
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
public class SelectSecondaryHeroButtonAdapter implements MenuButtonAdapter {
    private final SelectSecondaryHeroService selectSecondaryHeroService;
    private final HeroSelection heroSelection;
    private final Hero hero;

    @Override
    public @NotNull ItemStack getItem(@NotNull Player player) {
        ItemStack itemStack = new ItemStack(Material.WARPED_SIGN);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.displayName(Component.text("Set secondary hero", NamedTextColor.WHITE));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    @Override
    public void onClick(@NotNull MenuButtonClickContext context) {
        HeroSelectionQueueEntryMember member = this.heroSelection.getMember();
        if (member.getPrimaryHeroId() != null && member.getPrimaryHeroId().equals(this.hero.id())) {
            return;
        }
        if (member.getSecondaryHeroId() != null && member.getSecondaryHeroId().equals(this.hero.id())) {
            return;
        }
        if (member.getTertiaryHeroId() != null && member.getTertiaryHeroId().equals(this.hero.id())) {
            return;
        }

        this.selectSecondaryHeroService.playerSelectSecondaryHero(this.heroSelection, this.hero);
    }
}
