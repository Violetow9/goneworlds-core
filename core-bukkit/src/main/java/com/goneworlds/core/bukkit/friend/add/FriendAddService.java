package com.goneworlds.core.bukkit.friend.add;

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

public class FriendAddService {
    private static final Logger LOGGER = LoggerFactory.getLogger(FriendAddService.class);

    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final FriendMessageSender friendMessageSender;
    private final FriendAddStrategy friendAddStrategy;

    @Inject
    public FriendAddService(
            TaskService taskService,
            PlayerAdapter playerAdapter,
            FriendMessageSender friendMessageSender,
            FriendAddStrategy friendAddStrategy
    ) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.friendMessageSender = friendMessageSender;
        this.friendAddStrategy = friendAddStrategy;
    }

    public void addFriend(@NotNull Player player, @NotNull String targetName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(targetName);
        Preconditions.checkArgument(player.isConnected());

        if (player.getName().equalsIgnoreCase(targetName)) {
            this.friendMessageSender.sendFriendMessage(player, new CantDoThatFriendMessage());
            return;
        }

        this.friendAddStrategy.add(player.getUniqueId(), targetName)
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "An error occurred while player {} was trying to add friend {}",
                                player.getUniqueId(),
                                targetName,
                                throwable
                        );
                        return;
                    }

                    switch (response.getResponseCase()) {
                        case SUCCESS -> {
                            this.friendMessageSender.sendFriendMessage(
                                    player,
                                    new SuccessFriendAddMessage(targetName)
                            );
                        }
                        case ERROR -> {
                            switch (response.getError().getErrorCase()) {
                                case IS_ALREADY_FRIEND -> this.friendMessageSender.sendFriendMessage(
                                        player,
                                        new TargetAlreadyFriendMessage(targetName)
                                );
                                case REQUEST_ALREADY_PENDING -> this.friendMessageSender.sendFriendMessage(
                                        player,
                                        new FriendRequestPendingMessage()
                                );
                                case ERROR_NOT_SET -> this.friendMessageSender.sendFriendMessage(
                                        player,
                                        new InternalErrorFriendMessage()
                                );
                            }
                        }
                        case RESPONSE_NOT_SET -> {
                            LOGGER.error(
                                    "An error occurred while player {} was trying to add friend {}: response not set",
                                    player.getUniqueId(),
                                    targetName
                            );
                            this.friendMessageSender.sendFriendMessage(
                                    player,
                                    new InternalErrorFriendMessage()
                            );
                        }
                    }
                }).execute());

    }

    public void receiveFriendRequest(@NotNull UUID playerId, @NotNull String targetName) {
        Preconditions.checkNotNull(playerId);
        Preconditions.checkNotNull(targetName);

        Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
        this.friendMessageSender.sendFriendMessage(player, new FriendAddReceiveMessage(targetName));
    }
}
