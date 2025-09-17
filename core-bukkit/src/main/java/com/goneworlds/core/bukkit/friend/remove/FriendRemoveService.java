package com.goneworlds.core.bukkit.friend.remove;

import com.goneworlds.core.bukkit.friend.FriendMessageSender;
import com.goneworlds.core.bukkit.friend.InternalErrorFriendMessage;
import com.goneworlds.core.bukkit.friend.TargetNotFriendMessage;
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

public class FriendRemoveService {
    private static final Logger LOGGER = LoggerFactory.getLogger(FriendRemoveService.class);

    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final FriendMessageSender friendMessageSender;
    private final FriendRemoveStrategy friendRemoveStrategy;

    @Inject
    public FriendRemoveService(
            TaskService taskService,
            PlayerAdapter playerAdapter,
            FriendMessageSender friendMessageSender,
            FriendRemoveStrategy friendRemoveStrategy
    ) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.friendMessageSender = friendMessageSender;
        this.friendRemoveStrategy = friendRemoveStrategy;
    }

    public void removeFriend(@NotNull Player player, @NotNull String targetName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(targetName);
        Preconditions.checkArgument(player.isConnected());

        this.friendRemoveStrategy.remove(player.getUniqueId(), targetName)
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "An error occurred while player {} was trying to remove friend {}",
                                player.getUniqueId(),
                                targetName,
                                throwable
                        );
                        return;
                    }

                    switch (response.getResponseCase()) {
                        case SUCCESS -> this.friendMessageSender.sendFriendMessage(
                                player,
                                new SuccessFriendRemoveMessage(targetName)
                        );
                        case ERROR -> {
                            switch (response.getError().getErrorCase()) {
                                case IS_NOT_FRIEND -> this.friendMessageSender.sendFriendMessage(
                                        player,
                                        new TargetNotFriendMessage(targetName)
                                );
                                case ERROR_NOT_SET -> this.friendMessageSender.sendFriendMessage(
                                        player,
                                        new InternalErrorFriendMessage()
                                );
                            }
                        }
                        case RESPONSE_NOT_SET -> {
                            LOGGER.error(
                                    "An error occurred while player {} was trying to remove friend {}: response not set",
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

    public void friendRemoved(@NotNull UUID playerId, @NotNull String removerName) {
        Preconditions.checkNotNull(playerId);
        Preconditions.checkNotNull(removerName);

        Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
        this.friendMessageSender.sendFriendMessage(
                player,
                new FriendRemovedNotificationMessage(removerName)
        );
    }
}
