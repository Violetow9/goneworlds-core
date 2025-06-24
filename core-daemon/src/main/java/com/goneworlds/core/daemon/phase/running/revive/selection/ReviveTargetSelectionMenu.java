package com.goneworlds.core.daemon.phase.running.revive.selection;

import com.goneworlds.core.bukkit.menu.Menu;
import com.goneworlds.core.bukkit.menu.MenuAdapter;
import com.goneworlds.core.bukkit.menu.MenuButtonAdapter;
import com.goneworlds.core.bukkit.menu.MenuButtonClickContext;
import com.goneworlds.core.daemon.phase.running.revive.area.ReviveArea;
import com.goneworlds.core.daemon.player.GamePlayer;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 12/02/2025
 */

@RequiredArgsConstructor
public class ReviveTargetSelectionMenu implements MenuAdapter {
    private final PluginManager pluginManager;
    private final ReviveArea area;
    private final GamePlayer initiator;
    private final List<GamePlayer> targets;

    @Override
    public @NotNull Component getTitle(@NotNull Player player) {
        return Component.text("Select revive target", NamedTextColor.YELLOW);
    }

    @Override
    public void onOpen(@NotNull Player player, @NotNull Menu menu) {
        for (GamePlayer target : this.targets) {
            menu.add(new TargetButton(target));
        }
    }

    @RequiredArgsConstructor
    private class TargetButton implements MenuButtonAdapter {
        private final GamePlayer target;

        @Override
        public @NotNull ItemStack getItem(@NotNull Player player) {
            ItemStack itemStack = new ItemStack(Material.PLAYER_HEAD);
            itemStack.editMeta(itemMeta -> itemMeta.displayName(this.target.teamPrefixDisplayName()));
            return itemStack;
        }

        @Override
        public void onClick(@NotNull MenuButtonClickContext context) {
            pluginManager.callEvent(new ReviveSelectionEvent(
                    area,
                    initiator,
                    this.target
            ));
        }
    }
}
