package com.goneworlds.core.agora.hero.selection.confirm;

import com.goneworlds.core.agora.hero.selection.HeroSelection;
import com.goneworlds.core.agora.hero.selection.HeroSelectionQueueEntryMember;
import com.goneworlds.core.bukkit.menu.Menu;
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
public class HeroSelectionWaitConfirmButton implements MenuButtonAdapter {
    private final HeroSelectionConfirmService heroSelectionConfirmService;
    private final Menu menu;
    private final HeroSelection heroSelection;
    private final HeroSelectionQueueEntryMember queueEntryMember;

    @Override
    public @NotNull ItemStack getItem(@NotNull Player player) {
        ItemStack itemStack = new ItemStack(Material.YELLOW_CONCRETE);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.displayName(Component.text("Waiting for confirmation...", NamedTextColor.YELLOW));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    @Override
    public void onClick(@NotNull MenuButtonClickContext context) {
        boolean isCurrentPlayer = this.queueEntryMember.id().equals(this.heroSelection.playerId());
        if (!isCurrentPlayer) {
            return;
        }

        if (!this.heroSelection.getMember().isReady()) {
            return;
        }

//        for (int row = 1; row <= 6; row++) {
//            for (int column = 4; column <= 8; column++) {
//                this.menu.remove(row, column);
//            }
//        }
//        for (int row = 6; row <= 9; row++) {
//            for (int column = 0; column <= 8; column++) {
//                this.menu.remove(row, column);
//            }
//        }

        this.heroSelectionConfirmService.playerConfirmHeroSelection(this.heroSelection);
    }
}
