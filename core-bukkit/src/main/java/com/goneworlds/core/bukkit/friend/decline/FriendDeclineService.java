package com.goneworlds.core.bukkit.friend.decline;

import com.goneworlds.core.bukkit.friend.*;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.proto.astraeus.player.friend.DeclineResponse;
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

public class FriendDeclineService {
    private static final Logger LOGGER = LoggerFactory.getLogger(FriendDeclineService.class);

    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final FriendMessageSender friendMessageSender;
    private final FriendDeclineStrategy friendDeclineStrategy;

    @Inject
    public FriendDeclineService(
            TaskService taskService,
            PlayerAdapter playerAdapter,
            FriendMessageSender friendMessageSender,
            FriendDeclineStrategy friendDeclineStrategy
    ) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.friendMessageSender = friendMessageSender;
        this.friendDeclineStrategy = friendDeclineStrategy;
    }

    public void declineFriend(@NotNull Player player, @NotNull String targetName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(targetName);
        Preconditions.checkArgument(player.isConnected());

        if (player.getName().equalsIgnoreCase(targetName)) {
            this.friendMessageSender.sendFriendMessage(player, new CantDoThatFriendMessage());
            return;
        }

        this.friendDeclineStrategy.decline(player.getUniqueId(), targetName)
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "An error occurred while player {} was trying to decline friend {}",
                                player.getUniqueId(),
                                targetName,
                                throwable
                        );
                        return;
                    }

                    switch (response.getResponseCase()) {
                        case SUCCESS -> this.friendMessageSender.sendFriendMessage(
                                player,
                                new SuccessFriendDeclineMessage(targetName)
                        );
                        case ERROR -> {
                            DeclineResponse.Error error = response.getError();
                            switch (error.getErrorCase()) {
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
                                    "Received unknown response while player {} was trying to decline friend {}: {}",
                                    player.getUniqueId(),
                                    targetName,
                                    response
                            );

                            this.friendMessageSender.sendFriendMessage(player, new InternalErrorFriendMessage());
                        }
                    }
                }).execute());

    }

    public void friendDeclined(@NotNull UUID playerId, @NotNull String targetName) {
        Preconditions.checkNotNull(playerId);
        Preconditions.checkNotNull(targetName);

        Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
        this.friendMessageSender.sendFriendMessage(player, new FriendDeclineReceiveMessage(targetName));
    }
}
