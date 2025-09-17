package com.goneworlds.core.bukkit.group.lead;

import com.goneworlds.core.bukkit.group.*;
import com.goneworlds.core.bukkit.group.kick.*;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.proto.astraeus.group.KickResponse;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupLeadService {
    private static final Logger LOGGER = LoggerFactory.getLogger(GroupLeadService.class);

    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final GroupMessageSender groupMessageSender;
    private final GroupKickStrategy groupKickStrategy;

    @Inject
    public GroupLeadService(
            TaskService taskService,
            PlayerAdapter playerAdapter,
            GroupMessageSender groupMessageSender,
            GroupKickStrategy groupKickStrategy
    ) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.groupMessageSender = groupMessageSender;
        this.groupKickStrategy = groupKickStrategy;
    }

    public void transferLead(@NotNull Player player, @NotNull String targetName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(targetName);
        Preconditions.checkArgument(player.isConnected());

        UUID playerId = player.getUniqueId();

        if (player.getName().equalsIgnoreCase(targetName)) {
            this.groupMessageSender.sendGroupMessage(player, new CannotKickSelfGroupMessage());
            return;
        }

        this.groupKickStrategy.kick(playerId, targetName)
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "An error occurred while player {} was trying to kick {}",
                                player.getUniqueId(),
                                targetName,
                                throwable
                        );
                    }

                    if (response.hasSuccess()) {
                        this.groupMessageSender.sendGroupMessage(
                                player,
                                new SuccessGroupKickMessage(targetName)
                        );
                        return;
                    }

                    if (response.hasError()) {
                        KickResponse.Error error = response.getError();
                        switch (error.getErrorCase()) {
                            case NOT_IN_GROUP ->
                                    this.groupMessageSender.sendGroupMessage(player, new NotInGroupMessage());
                            case NOT_GROUP_LEADER ->
                                    this.groupMessageSender.sendGroupMessage(player, new NotLeaderGroupMessage());
                            case TARGET_NOT_IN_GROUP ->
                                    this.groupMessageSender.sendGroupMessage(player, new TargetNotInGroupMessage(targetName));
                            case ERROR_NOT_SET -> {
                                LOGGER.error("Received ERROR_NOT_SET from group kick strategy for player {}", player.getUniqueId());
                                this.groupMessageSender.sendGroupMessage(player, new InternalErrorGroupMessage());
                            }
                        }
                        return;
                    }

                    LOGGER.error("Received RESPONSE_NOT_SET from group kick strategy for player {}", player.getUniqueId());
                    this.groupMessageSender.sendGroupMessage(player, new InternalErrorGroupMessage());
                }).execute());
    }

    public void leaderChanged(@NotNull UUID playerId, @NotNull String kickedPlayerName) {
        Preconditions.checkNotNull(playerId);
        Preconditions.checkNotNull(kickedPlayerName);

        Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();

        if (player.getName().equalsIgnoreCase(kickedPlayerName)) {
            this.groupMessageSender.sendGroupMessage(player, new PlayerKickGroupMessage());
            return;
        }

        this.groupMessageSender.sendGroupMessage(
                player,
                new MemberKickGroupMessage(kickedPlayerName)
        );
    }
}
