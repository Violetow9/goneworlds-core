package com.goneworlds.core.agora.heroselection;

import com.goneworlds.core.agora.heroselection.leave.HeroSelectionLeaveButton;
import com.goneworlds.core.agora.heroselection.leave.HeroSelectionLeaveService;
import com.goneworlds.core.agora.heroselection.select.HeroSelectionClearButton;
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
    private final HeroSelectionRepository heroSelectionRepository;
    private final HeroSelectionLeaveService heroSelectionLeaveService;
    private final HeroSelectionFiller heroSelectionFiller;
    private final HeroSelection heroSelection;

    @Override
    public @NotNull Component getTitle(@NotNull Player player) {
        return Component.text("\uF001" + "\uF003");
    }

    @Override
    public void onClose(@NotNull Player player) {
        this.heroSelectionLeaveService.leaveHeroSelection(player);
    }

    @Override
    public void onOpen(@NotNull Player player, @NotNull Menu menu) {
        menu.set(5, 2, new HeroSelectionLeaveButton(
                this.heroSelectionLeaveService
        ));
        menu.set(5, 4, new HeroSelectionJoinQueueButtonAdapter(
                this.menuService,
                this.queueJoinService,
                this.heroSelectionRepository,
                this.heroSelection.queueEntry()
        ));
        menu.set(5, 6, new HeroSelectionClearButton(this.heroSelection.getMember()));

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

        this.heroSelectionFiller.fillHeroes(menu, this.heroSelection);
    }
}
