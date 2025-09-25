package com.goneworlds.core.agora.lobbyselector;

import com.goneworlds.core.agora.lobbyselector.join.LobbySelectorJoinEvent;
import com.goneworlds.core.bukkit.api.menu.MenuButton;
import com.goneworlds.core.bukkit.api.menu.MenuButtons;
import com.goneworlds.core.bukkit.api.menu.MenuOpenHandler;
import com.goneworlds.core.bukkit.api.menu.MenuTitleProvider;
import com.goneworlds.core.common.server.ServerId;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class LobbySelectorMenuOpenHandler implements MenuOpenHandler, MenuTitleProvider {
    private final PluginManager pluginManager;
    private final String serverId;
    private final LobbySelectorRepository lobbySelectorRepository;

    @Inject
    public LobbySelectorMenuOpenHandler(
            PluginManager pluginManager,
            @ServerId String serverId,
            LobbySelectorRepository lobbySelectorRepository
    ) {
        this.pluginManager = pluginManager;
        this.serverId = serverId;
        this.lobbySelectorRepository = lobbySelectorRepository;
    }

    @Override
    public @NotNull Component getTitle(@NotNull Player player) {
        return Component.text("Lobby Selector", NamedTextColor.AQUA);
    }

    @Override
    public void handleOpen(@NotNull Player player, @NotNull MenuButtons buttons) {
        buttons.removeRectangle(9, 53);

        buttons.fillRow(0, MenuButton.of(() -> {
            ItemStack itemStack = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
            ItemMeta itemMeta = itemStack.getItemMeta();
            itemMeta.displayName(Component.text(" ", NamedTextColor.WHITE));
            itemStack.setItemMeta(itemMeta);
            return itemStack;
        }));

        buttons.set(0, MenuButton.of(() -> {
            ItemStack itemStack = new ItemStack(Material.PAPER);
            ItemMeta itemMeta = itemStack.getItemMeta();
            itemMeta.displayName(Component.text("Refresh", NamedTextColor.YELLOW));
            itemStack.setItemMeta(itemMeta);
            return itemStack;
        }, context -> handleOpen(player, buttons)));

        buttons.set(8, MenuButton.CLOSE_BUTTON);

        for (LobbySelectorEntry lobby : this.lobbySelectorRepository.findAll()) {
            buttons.add(MenuButton.of(() -> {
                        Material woolColor = getWoolColor(lobby.getPlayerCount(), lobby.getMaxPlayerCount());
                        ItemStack itemStack = new ItemStack(woolColor);
                        ItemMeta itemMeta = itemStack.getItemMeta();
                        itemMeta.displayName(Component.text(lobby.getServerName(), NamedTextColor.GREEN));
                        itemMeta.lore(List.of(
                                Component.empty(),
                                Component.text("Players: " + lobby.getPlayerCount() + "/" + lobby.getMaxPlayerCount(), NamedTextColor.GRAY),
                                Component.empty(),
                                this.serverId.equals(lobby.getServerId()) ?
                                        Component.text("You are in this lobby", NamedTextColor.GRAY) :
                                        Component.text("Click to join", NamedTextColor.GRAY)
                        ));
                        itemStack.setItemMeta(itemMeta);
                        return itemStack;
                    }, context -> this.pluginManager.callEvent(new LobbySelectorJoinEvent(
                            player, lobby)))
            );
        }
    }

    /*
 Wool color rule system depending on the lobby current players count and max players count
 If the lobby is full, the wool color will be red
 If the lobby is almost full (around 80%), the wool color will be orange
 If the lobby is half full, the wool color will be yellow
 Or, the wool color will be green
*/
    private @NotNull Material getWoolColor(int playerCount, int maxPlayerCount) {
        if (playerCount >= maxPlayerCount) {
            return Material.RED_WOOL;
        } else if (playerCount >= maxPlayerCount * 0.8) {
            return Material.ORANGE_WOOL;
        } else if (playerCount >= maxPlayerCount * 0.5) {
            return Material.YELLOW_WOOL;
        } else {
            return Material.GREEN_WOOL;
        }
    }
}
