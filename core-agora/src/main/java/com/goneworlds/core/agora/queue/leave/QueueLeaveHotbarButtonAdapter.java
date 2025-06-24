package com.goneworlds.core.agora.queue.leave;

import com.goneworlds.core.bukkit.hotbar.HotbarButtonAdapter;
import com.goneworlds.core.bukkit.hotbar.HotbarButtonClickContext;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 12/05/2024
 */

public class QueueLeaveHotbarButtonAdapter implements HotbarButtonAdapter {
    private final QueueLeaveService queueLeaveService;

    @Inject
    public QueueLeaveHotbarButtonAdapter(QueueLeaveService queueLeaveService) {
        this.queueLeaveService = queueLeaveService;
    }

    @Override
    public @NotNull ItemStack getItem(@NotNull Player player) {
        ItemStack itemStack = new ItemStack(Material.RED_DYE);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.displayName(Component.text("Leave queue", NamedTextColor.RED)
                .append(Component.space())
                .append(Component.text("(Right Click)", NamedTextColor.GRAY)));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    @Override
    public void onClick(@NotNull HotbarButtonClickContext clickContext) {
        this.queueLeaveService.playerLeaveQueue(clickContext.player());
    }
}
