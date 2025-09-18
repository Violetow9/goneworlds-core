package com.goneworlds.core.bukkit.friend.request;

import com.goneworlds.core.bukkit.friend.FriendCommandExecutor;
import com.goneworlds.core.bukkit.friend.request.accept.FriendRequestAcceptEvent;
import com.goneworlds.core.bukkit.friend.request.cancel.FriendRequestCancelEvent;
import com.goneworlds.core.bukkit.friend.request.decline.FriendRequestDeclineEvent;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class FriendRequestCommandExecutor implements FriendCommandExecutor {
    private final PluginManager pluginManager;

    @Inject
    public FriendRequestCommandExecutor(
            PluginManager pluginManager
    ) {
        this.pluginManager = pluginManager;
    }

    @Override
    public boolean execute(@NotNull Player sender, @NotNull String[] arguments) {
        if (arguments.length != 2) {
            sender.sendMessage("Usage: /friend request <accept/decline/cancel> <player>");
            return false;
        }

        String action = arguments[0];
        String targetName = arguments[1];

        return switch (action) {
            case "accept" -> {
                this.pluginManager.callEvent(new FriendRequestAcceptEvent(sender, targetName));
                yield true;
            }
            case "decline" -> {
                this.pluginManager.callEvent(new FriendRequestDeclineEvent(sender, targetName));
                yield true;
            }
            case "cancel" -> {
                this.pluginManager.callEvent(new FriendRequestCancelEvent(sender, targetName));
                yield true;
            }
            default -> {
                sender.sendMessage("Usage: /group invitation <accept/decline> <player>");
                yield false;
            }
        };
    }
}
