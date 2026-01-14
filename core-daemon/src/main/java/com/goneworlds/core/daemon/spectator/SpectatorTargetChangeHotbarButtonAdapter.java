package com.goneworlds.core.daemon.spectator;

import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonAdapter;
import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonClickContext;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 1/28/25
 */

@Singleton
public class SpectatorTargetChangeHotbarButtonAdapter implements HotbarButtonAdapter {
    private final SpectatorService spectatorService;
    private final ItemStack item;

    @Inject
    public SpectatorTargetChangeHotbarButtonAdapter(SpectatorService spectatorService) {
        this.spectatorService = spectatorService;
        this.item = ItemStack.of(Material.CLOCK);
        this.item.editMeta(itemMeta ->
                itemMeta.customName(text("Change target", NamedTextColor.GREEN)
                        .appendSpace()
                        .append(text("(Right click)", NamedTextColor.GRAY)))
        );
    }

    @Override
    public @NotNull ItemStack getItem(@NotNull Player player) {
        return this.item.clone();
    }

    @Override
    public void onClick(@NotNull HotbarButtonClickContext clickContext) {
        clickContext.player().closeInventory(InventoryCloseEvent.Reason.PLAYER);
        this.spectatorService.changeTarget(clickContext.player());
    }
}
