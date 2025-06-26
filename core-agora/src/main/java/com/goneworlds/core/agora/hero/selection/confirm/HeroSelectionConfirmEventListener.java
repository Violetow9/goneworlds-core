package com.goneworlds.core.agora.hero.selection.confirm;

import com.goneworlds.core.agora.hero.selection.HeroSelectionQueueEntryMember;
import com.goneworlds.core.bukkit.menu.Menu;
import com.goneworlds.core.bukkit.menu.MenuButton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

/**
 * Created by Violetow9 on 1/9/25
 */

public class HeroSelectionConfirmEventListener implements Listener {
    private static final ItemStack CONFIRMED_ITEM = new ItemStack(Material.GREEN_CONCRETE);

    static {
        ItemMeta itemMeta = CONFIRMED_ITEM.getItemMeta();
        itemMeta.displayName(Component.text("Hero selection confirmed", NamedTextColor.GREEN));
        CONFIRMED_ITEM.setItemMeta(itemMeta);
    }

    @EventHandler
    public void onConfirm(HeroSelectionConfirmEvent event) {
        HeroSelectionQueueEntryMember queueEntryMember = event.getQueueEntryMember();
        Menu menu = event.getMenu();
        menu.set(queueEntryMember.getRow(), 4, MenuButton.of(() -> CONFIRMED_ITEM));
    }
}
