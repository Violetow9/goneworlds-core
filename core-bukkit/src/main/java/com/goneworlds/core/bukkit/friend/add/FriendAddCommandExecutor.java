package com.goneworlds.core.bukkit.friend.add;

import com.goneworlds.core.bukkit.friend.FriendCommandExecutor;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/14/25
 */

@Singleton
public class FriendAddCommandExecutor implements FriendCommandExecutor {
    private final FriendAddService friendAddService;

    @Inject
    public FriendAddCommandExecutor(FriendAddService friendAddService) {
        this.friendAddService = friendAddService;
    }

    @Override
    public boolean execute(@NotNull Player sender, @NotNull String[] arguments) {
        if (arguments.length != 1) {
            sender.sendMessage(Component.text("Usage: /friend add <player>"));
            return false;
        }
        String targetName = arguments[0];
        this.friendAddService.addFriend(sender, targetName);
        return true;
    }
}
