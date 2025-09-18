package com.goneworlds.core.bukkit.friend.remove;

import com.goneworlds.core.bukkit.friend.FriendCommandExecutor;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/14/25
 */

public class FriendRemoveCommandExecutor implements FriendCommandExecutor {
    private final PluginManager pluginManager;

    @Inject
    public FriendRemoveCommandExecutor(PluginManager pluginManager) {
        this.pluginManager = pluginManager;
    }

    @Override
    public boolean execute(@NotNull Player sender, @NotNull String[] arguments) {
        if (arguments.length != 1) {
            sender.sendMessage(Component.text("Usage: /friend remove <player>"));
            return false;
        }
        String targetName = arguments[0];
        this.pluginManager.callEvent(new FriendRemoveEvent(sender, targetName));
        return true;
    }
}
