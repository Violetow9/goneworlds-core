package com.goneworlds.core.bukkit.friend.request.accept;

import com.goneworlds.core.bukkit.friend.FriendCommandExecutor;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/14/25
 */

public class FriendRequestAcceptCommandExecutor implements FriendCommandExecutor {
    private final PluginManager pluginManager;

    @Inject
    public FriendRequestAcceptCommandExecutor(PluginManager pluginManager) {
        this.pluginManager = pluginManager;
    }

    @Override
    public boolean execute(@NotNull Player sender, @NotNull String[] arguments) {
        if (arguments.length != 1) {
            sender.sendMessage(Component.text("Usage: /friend accept <player>"));
            return false;
        }
        String targetName = arguments[0];
        this.pluginManager.callEvent(new FriendRequestAcceptEvent(sender, targetName));
        return true;
    }
}
