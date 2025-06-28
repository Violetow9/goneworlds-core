package com.goneworlds.core.agora.hero.selection.select;

import com.goneworlds.core.agora.hero.Hero;
import com.goneworlds.core.agora.hero.selection.HeroSelection;
import com.goneworlds.core.agora.hero.selection.HeroSelectionQueueEntryMember;
import com.goneworlds.core.bukkit.menu.Menu;
import com.goneworlds.core.bukkit.menu.MenuButton;
import com.goneworlds.core.bukkit.menu.MenuButtonAdapter;
import com.goneworlds.core.bukkit.menu.MenuButtonClickContext;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 08/01/2025
 */

@RequiredArgsConstructor
public class SelectHeroButtonAdapter implements MenuButtonAdapter {
    private final SelectHeroService selectHeroService;
    private final Menu menu;
    private final HeroSelection heroSelection;
    private final Hero hero;

    @Override
    public @NotNull ItemStack getItem(@NotNull Player player) {
        ItemStack itemStack = this.hero.icon().clone();
        itemStack.editMeta(meta -> meta.lore(List.of(
                Component.empty(),
                Component.text("Left-click to select", NamedTextColor.WHITE)
                        .appendSpace()
                        .append(Component.text(this.hero.name(), NamedTextColor.GOLD)),
                Component.text("Right-click to view details", NamedTextColor.WHITE)
        )));
        return itemStack;
    }

    @Override
    public void onClick(@NotNull MenuButtonClickContext context) {
        switch (context.click().clickType()) {
            case LEFT -> {
                HeroSelectionQueueEntryMember member = this.heroSelection.getMember();
                if (member.isHeroSelected(this.hero)) {
                    return;
                }

                SelectHeroPriority priority = SelectHeroPriorityUtils
                        .getNextPriority(member.heroSelectionPriorities())
                        .orElse(null);
                if (priority == null) {
                    return;
                }

                this.selectHeroService.playerSelectHero(
                        this.menu,
                        this.heroSelection.queueEntry(),
                        member,
                        this.hero,
                        priority
                );
            }
            case RIGHT -> {
                context.menu().removeRectangle(54, 89);
                context.menu().set(67, MenuButton.of(this.hero.icon()));
            }
            default -> {
            }
        }
    }
}
