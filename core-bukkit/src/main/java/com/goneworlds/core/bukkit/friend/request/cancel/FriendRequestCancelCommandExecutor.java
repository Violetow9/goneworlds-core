package com.goneworlds.core.bukkit.friend.request.cancel;

import com.goneworlds.core.bukkit.friend.FriendCommandExecutor;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/14/25
 */

public class FriendRequestCancelCommandExecutor implements FriendCommandExecutor {
    private final PluginManager pluginManager;

    @Inject
    public FriendRequestCancelCommandExecutor(PluginManager pluginManager) {
        this.pluginManager = pluginManager;
    }

    @Override
    public boolean execute(@NotNull Player sender, @NotNull String[] arguments) {
        if (arguments.length != 1) {
            sender.sendMessage(Component.text("Usage: /friend request cancel <player>"));
            return false;
        }
        String targetName = arguments[0];
        this.pluginManager.callEvent(new FriendRequestCancelEvent(sender, targetName));
        return true;
    }
}
