package com.goneworlds.core.bukkit.friend.cancel;

import com.goneworlds.core.bukkit.friend.FriendCommandExecutor;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/14/25
 */

public class FriendCancelCommandExecutor implements FriendCommandExecutor {
    private final FriendCancelService friendCancelService;

    @Inject
    public FriendCancelCommandExecutor(FriendCancelService friendCancelService) {
        this.friendCancelService = friendCancelService;
    }

    @Override
    public boolean execute(@NotNull Player sender, @NotNull String[] arguments) {
        if (arguments.length != 1) {
            sender.sendMessage(Component.text("Usage: /friend cancel <player>"));
            return false;
        }
        String targetName = arguments[0];
        this.friendCancelService.cancelFriend(sender, targetName);
        return true;
    }
}
