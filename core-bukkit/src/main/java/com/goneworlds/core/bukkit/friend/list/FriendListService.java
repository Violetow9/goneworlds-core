package com.goneworlds.core.bukkit.friend.list;

import com.goneworlds.core.bukkit.friend.FriendMessageSender;
import com.goneworlds.core.bukkit.friend.InternalErrorFriendMessage;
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
    private final FriendListMapper friendListMapper;
    private final FriendListStrategy friendListStrategy;
    private final FriendMessageSender friendMessageSender;

    @Inject
    public FriendListService(
            TaskService taskService,
            FriendListMapper friendListMapper,
            FriendListStrategy friendListStrategy,
            FriendMessageSender friendMessageSender
    ) {
        this.taskService = taskService;
        this.friendListMapper = friendListMapper;
        this.friendListStrategy = friendListStrategy;
        this.friendMessageSender = friendMessageSender;
    }

    public void listFriends(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        this.friendListStrategy.listFriends(player.getUniqueId())
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "An error occurred while player {} was trying to list their friends",
                                player.getUniqueId(),
                                throwable
                        );
                        return;
                    }

                    switch (response.getResponseCase()) {
                        case SUCCESS -> {
                            FriendList friendList = this.friendListMapper.fromProto(response.getSuccess().getPlayersList());
                            this.friendMessageSender.sendFriendMessage(player, new FriendListMessage(friendList));
                        }
                        case RESPONSE_NOT_SET -> {
                            LOGGER.error(
                                    "Received a RESPONSE_NOT_SET while player {} was trying to list their friends",
                                    player.getUniqueId()
                            );
                            this.friendMessageSender.sendFriendMessage(
                                    player,
                                    new InternalErrorFriendMessage()
                            );
                        }
                    }
                }).execute());
    }
}
