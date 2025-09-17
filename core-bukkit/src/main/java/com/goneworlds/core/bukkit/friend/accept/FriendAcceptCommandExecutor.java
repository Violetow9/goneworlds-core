package com.goneworlds.core.bukkit.friend.accept;

import com.goneworlds.core.bukkit.friend.FriendCommandExecutor;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/14/25
 */

public class FriendAcceptCommandExecutor implements FriendCommandExecutor {
    private final FriendAcceptService friendAcceptService;

    @Inject
    public FriendAcceptCommandExecutor(FriendAcceptService friendAcceptService) {
        this.friendAcceptService = friendAcceptService;
    }

    @Override
    public boolean execute(@NotNull Player sender, @NotNull String[] arguments) {
        if (arguments.length != 1) {
            sender.sendMessage(Component.text("Usage: /friend accept <player>"));
            return false;
        }
        String targetName = arguments[0];
        this.friendAcceptService.acceptFriend(sender, targetName);
        return true;
    }
}
