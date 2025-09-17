package com.goneworlds.core.bukkit.friend.cancel;

import com.goneworlds.core.bukkit.friend.*;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 17/09/2025
 */

public class FriendCancelService {
    private static final Logger LOGGER = LoggerFactory.getLogger(FriendCancelService.class);

    private final TaskService taskService;
    private final FriendMessageSender friendMessageSender;
    private final FriendCancelStrategy friendCancelStrategy;

    @Inject
    public FriendCancelService(
            TaskService taskService,
            FriendMessageSender friendMessageSender,
            FriendCancelStrategy friendCancelStrategy
    ) {
        this.taskService = taskService;
        this.friendMessageSender = friendMessageSender;
        this.friendCancelStrategy = friendCancelStrategy;
    }

    public void cancelFriend(@NotNull Player player, @NotNull String targetName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(targetName);
        Preconditions.checkArgument(player.isConnected());

        if (player.getName().equalsIgnoreCase(targetName)) {
            this.friendMessageSender.sendFriendMessage(player, new CantDoThatFriendMessage());
            return;
        }

        this.friendCancelStrategy.decline(player.getUniqueId(), targetName)
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "An error occurred while player {} was trying to cancel friend {}",
                                player.getUniqueId(),
                                targetName,
                                throwable
                        );
                        return;
                    }

                    switch (response.getResponseCase()) {
                        case SUCCESS -> this.friendMessageSender.sendFriendMessage(
                                player,
                                new SuccessFriendCancelMessage(targetName)
                        );
                        case ERROR -> {
                            switch (response.getError().getErrorCase()) {
                                case IS_ALREADY_FRIEND -> this.friendMessageSender.sendFriendMessage(
                                        player,
                                        new TargetAlreadyFriendMessage(targetName)
                                );
                                case FRIEND_REQUEST_NOT_FOUND -> this.friendMessageSender.sendFriendMessage(
                                        player,
                                        new FriendRequestNotFoundMessage(targetName)
                                );
                                case ERROR_NOT_SET -> this.friendMessageSender.sendFriendMessage(
                                        player,
                                        new InternalErrorFriendMessage()
                                );
                            }
                        }
                        case RESPONSE_NOT_SET -> {
                            LOGGER.error(
                                    "An error occurred while player {} was trying to cancel friend {}: response not set",
                                    player.getUniqueId(),
                                    targetName
                            );

                            this.friendMessageSender.sendFriendMessage(player, new InternalErrorFriendMessage());
                        }
                    }
                }).execute());

    }
}
