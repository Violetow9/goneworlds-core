package com.goneworlds.core.agora.queue.leave;

import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonAdapter;
import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonClickContext;
import com.google.inject.Inject;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 (Paquito) on 12/05/2024
 */

public class LeaveHotbarButtonAdapter implements HotbarButtonAdapter {
    private final LeaveService leaveService;

    @Inject
    public LeaveHotbarButtonAdapter(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    @Override
    public @NotNull ItemStack getItem(@NotNull Player player) {
        ItemStack itemStack = new ItemStack(Material.RED_DYE);
        itemStack.editMeta(itemMeta -> itemMeta.customName(
                text("Leave queue", NamedTextColor.RED)
        ));
        return itemStack;
    }

    @Override
    public void onClick(@NotNull HotbarButtonClickContext clickContext) {
        this.leaveService.leaveQueue(clickContext.player());
    }
}
