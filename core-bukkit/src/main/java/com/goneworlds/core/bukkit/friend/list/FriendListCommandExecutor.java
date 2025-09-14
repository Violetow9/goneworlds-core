package com.goneworlds.core.bukkit.friend.list;

import com.goneworlds.core.bukkit.friend.FriendCommandExecutor;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/14/25
 */

public class FriendListCommandExecutor implements FriendCommandExecutor {
    private final FriendListService friendListService;

    @Inject
    public FriendListCommandExecutor(FriendListService friendListService) {
        this.friendListService = friendListService;
    }

    @Override
    public boolean execute(@NotNull Player sender, @NotNull String[] arguments) {
        this.friendListService.listFriends(sender);
        return true;
    }
}
