package com.goneworlds.core.bukkit.friend.list;

import com.goneworlds.core.bukkit.friend.FriendMessageSender;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 14/09/2025
 */

public class FriendListService {
    private static final Logger LOGGER = LoggerFactory.getLogger(FriendListService.class);

    private final TaskService taskService;
    private final FriendListProvider friendListProvider;
    private final FriendMessageSender friendMessageSender;

    @Inject
    public FriendListService(
            TaskService taskService,
            FriendListProvider friendListProvider,
            FriendMessageSender friendMessageSender
    ) {
        this.taskService = taskService;
        this.friendListProvider = friendListProvider;
        this.friendMessageSender = friendMessageSender;
    }

    public void listFriends(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        this.friendListProvider.fetchFriendList(player.getUniqueId())
                .orTimeout(10, TimeUnit.SECONDS)
                .exceptionally(throwable -> {
                    LOGGER.error("Error fetching friend list for player {}", player.getUniqueId(), throwable);
                    return null;
                })
                .thenAccept(friendList ->
                        this.taskService.newSyncTask(() ->
                                this.friendMessageSender.sendFriendMessage(
                                        player,
                                        new FriendListMessage(friendList)
                                )
                        ).execute()
                );
    }
}
