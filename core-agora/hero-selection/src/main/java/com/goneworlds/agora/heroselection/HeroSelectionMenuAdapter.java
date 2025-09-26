package com.goneworlds.agora.heroselection;

import com.goneworlds.agora.heroselection.clear.ClearButtonAdapter;
import com.goneworlds.agora.heroselection.leave.LeaveService;
import com.goneworlds.core.bukkit.api.buttons.*;
import com.goneworlds.core.bukkit.api.menu.MenuButtons;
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
public class HeroSelectionMenuAdapter implements MenuOpenHandler, MenuCloseHandler, MenuTitleProvider {
    private final HeroSelectionRepository heroSelectionRepository;
    private final LeaveService leaveService;
    private final HeroSelectionFiller heroSelectionFiller;
    private final HeroSelection heroSelection;

    @Override
    public @NotNull Component getTitle(@NotNull Player player) {
        return Component.text("\uF001" + "\uF003");
    }

    @Override
    public void onClose(@NotNull Player player) {
        this.leaveService.leaveHeroSelection(player);
    }

    @Override
    public void handleOpen(@NotNull Player player, @NotNull MenuButtons buttons) {
        buttons.set(5, 4, new JoinQueueMenuButtonAdapter(
                this.menuService,
                this.queueJoinService,
                this.heroSelectionRepository,
                this.heroSelection.queueEntry()
        ));
        buttons.set(5, 6, new ClearButtonAdapter(this.heroSelection.getMember()));

        for (HeroSelectionQueueEntryMember member : this.heroSelection.queueEntry().members()) {
            buttons.set(0, member.column(), MenuButton.of(() -> {
                ItemStack itemStack = new ItemStack(Material.PLAYER_HEAD);
                itemStack.editMeta(SkullMeta.class, skullMeta -> {
                    skullMeta.setPlayerProfile(player.getPlayerProfile());
                    skullMeta.displayName(Component.text(member.name(), NamedTextColor.GREEN));
                    skullMeta.addItemFlags(ItemFlag.values());
                });
                return itemStack;
            }));
        }

        this.heroSelectionFiller.fillHeroes(buttons, this.heroSelection);
    }
}
