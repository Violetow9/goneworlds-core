package com.goneworlds.core.bukkit.friend.decline;

import com.goneworlds.core.bukkit.friend.FriendCommandExecutor;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/14/25
 */

public class FriendDeclineCommandExecutor implements FriendCommandExecutor {
    private final FriendDeclineService friendDeclineService;

    @Inject
    public FriendDeclineCommandExecutor(FriendDeclineService friendDeclineService) {
        this.friendDeclineService = friendDeclineService;
    }

    @Override
    public boolean execute(@NotNull Player sender, @NotNull String[] arguments) {
        if (arguments.length != 1) {
            sender.sendMessage(Component.text("Usage: /friend decline <player>"));
            return false;
        }
        String targetName = arguments[0];
        this.friendDeclineService.declineFriend(sender, targetName);
        return true;
    }
}
