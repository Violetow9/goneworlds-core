package com.goneworlds.core.bukkit.friend.accept;

import com.goneworlds.core.bukkit.friend.*;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 17/09/2025
 */

public class FriendAcceptService {
    private static final Logger LOGGER = LoggerFactory.getLogger(FriendAcceptService.class);

    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final FriendMessageSender friendMessageSender;
    private final FriendAcceptStrategy friendAcceptStrategy;

    @Inject
    public FriendAcceptService(
            TaskService taskService,
            PlayerAdapter playerAdapter,
            FriendMessageSender friendMessageSender,
            FriendAcceptStrategy friendAcceptStrategy
    ) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.friendMessageSender = friendMessageSender;
        this.friendAcceptStrategy = friendAcceptStrategy;
    }

    public void acceptFriend(@NotNull Player player, @NotNull String targetName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(targetName);
        Preconditions.checkArgument(player.isConnected());

        if (player.getName().equalsIgnoreCase(targetName)) {
            this.friendMessageSender.sendFriendMessage(player, new CantDoThatFriendMessage());
            return;
        }

        this.friendAcceptStrategy.accept(player.getUniqueId(), targetName)
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "An error occurred while player {} was trying to accept friend {}",
                                player.getUniqueId(),
                                targetName,
                                throwable
                        );
                        return;
                    }

                    switch (response.getResponseCase()) {
                        case SUCCESS -> this.friendMessageSender.sendFriendMessage(
                                player,
                                new SuccessFriendAcceptMessage(targetName)
                        );
                        case ERROR -> {
                            switch (response.getError().getErrorCase()) {
                                case FRIEND_REQUEST_NOT_FOUND -> this.friendMessageSender.sendFriendMessage(
                                        player,
                                        new FriendRequestNotFoundMessage(targetName)
                                );
                                case IS_ALREADY_FRIEND -> this.friendMessageSender.sendFriendMessage(
                                        player,
                                        new TargetAlreadyFriendMessage(targetName)
                                );
                                case ERROR_NOT_SET -> this.friendMessageSender.sendFriendMessage(
                                        player,
                                        new InternalErrorFriendMessage()
                                );
                            }
                        }
                        case RESPONSE_NOT_SET -> {
                            LOGGER.error("No response set when player {} was trying to accept friend {}", player.getUniqueId(), targetName);
                            this.friendMessageSender.sendFriendMessage(
                                    player,
                                    new InternalErrorFriendMessage()
                            );
                        }
                    }
                }).execute());
    }

    public void receiveFriendAcceptedNotification(@NotNull UUID playerId, @NotNull String targetName) {
        Preconditions.checkNotNull(playerId);
        Preconditions.checkNotNull(targetName);

        Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
        this.friendMessageSender.sendFriendMessage(player, new FriendAcceptRequestNotificationMessage(targetName));
    }
}
