package com.goneworlds.core.daemon.phase.running.spectator;

import com.goneworlds.core.bukkit.hotbar.Hotbar;
import com.goneworlds.core.bukkit.hotbar.HotbarAdapter;
import com.goneworlds.core.bukkit.hotbar.HotbarButton;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 03/01/2025
 */

public class SpectatorHotbarAdapter implements HotbarAdapter {
    private final SpectatorTargetChangeHotbarButtonAdapter spectatorTargetChangeHotbarButtonAdapter;

    @Inject
    public SpectatorHotbarAdapter(
            SpectatorTargetChangeHotbarButtonAdapter spectatorTargetChangeHotbarButtonAdapter
    ) {
        this.spectatorTargetChangeHotbarButtonAdapter = spectatorTargetChangeHotbarButtonAdapter;
    }

    @Override
    public void execute(@NotNull Player player, @NotNull Hotbar hotbar) {
        hotbar.set(0, this.spectatorTargetChangeHotbarButtonAdapter);
        hotbar.set(8, HotbarButton.of(() -> {
            ItemStack itemStack = new ItemStack(Material.BAMBOO_DOOR);
            ItemMeta itemMeta = itemStack.getItemMeta();
            itemMeta.displayName(Component.text("Return to lobby", NamedTextColor.RED));
            itemStack.setItemMeta(itemMeta);
            return itemStack;
        }, context -> context.player().performCommand("hub")));
    }
}
