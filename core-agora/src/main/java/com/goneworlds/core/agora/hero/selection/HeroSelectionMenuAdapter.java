package com.goneworlds.core.agora.hero.selection;

import com.goneworlds.core.agora.hero.Hero;
import com.goneworlds.core.agora.hero.HeroRepository;
import com.goneworlds.core.agora.hero.selection.leave.HeroSelectionLeaveButton;
import com.goneworlds.core.agora.hero.selection.leave.HeroSelectionLeaveService;
import com.goneworlds.core.agora.hero.selection.select.SelectHeroButtonAdapter;
import com.goneworlds.core.agora.hero.selection.select.SelectHeroService;
import com.goneworlds.core.agora.queue.join.QueueJoinService;
import com.goneworlds.core.bukkit.menu.Menu;
import com.goneworlds.core.bukkit.menu.MenuAdapter;
import com.goneworlds.core.bukkit.menu.MenuButton;
import com.goneworlds.core.bukkit.menu.MenuService;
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
public class HeroSelectionMenuAdapter implements MenuAdapter {
    private final MenuService menuService;
    private final QueueJoinService queueJoinService;
    private final HeroRepository heroRepository;
    private final HeroSelectionRepository heroSelectionRepository;
    private final HeroSelectionLeaveService heroSelectionLeaveService;
    private final SelectHeroService selectHeroService;
    private final HeroSelection heroSelection;

    @Override
    public @NotNull Component getTitle(@NotNull Player player) {
        return Component.text("Hero selection", NamedTextColor.GREEN);
    }

    @Override
    public void onClose(@NotNull Player player) {
        this.heroSelectionLeaveService.leaveHeroSelection(player);
    }

    @Override
    public void onOpen(@NotNull Player player, @NotNull Menu menu) {
        menu.set(5, 3, new HeroSelectionLeaveButton());
        menu.set(5, 6, new HeroSelectionJoinQueueButtonAdapter(
                this.menuService,
                this.queueJoinService,
                this.heroSelectionRepository,
                this.heroSelection.queueEntry()
        ));

        for (HeroSelectionQueueEntryMember member : this.heroSelection.queueEntry().members()) {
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

        int heroStartingSlot = 54;
        for (Hero hero : this.heroRepository.getAll()) {
            menu.set(heroStartingSlot++, new SelectHeroButtonAdapter(
                    this.selectHeroService,
                    menu,
                    this.heroSelection,
                    hero
            ));
        }
    }
}
