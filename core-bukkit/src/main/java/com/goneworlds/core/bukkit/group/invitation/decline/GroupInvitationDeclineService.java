package com.goneworlds.core.bukkit.group.invitation.decline;

import com.goneworlds.core.bukkit.group.*;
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
 * Created by Violetow9 on 18/01/2025
 */

public class GroupInvitationDeclineService {
    private static final Logger LOGGER = LoggerFactory.getLogger(GroupInvitationDeclineService.class);

    private final TaskService taskService;
    private final GroupMessageSender groupMessageSender;
    private final GroupInvitationDeclineStrategy groupInvitationDeclineStrategy;

    @Inject
    public GroupInvitationDeclineService(
            TaskService taskService,
            GroupMessageSender groupMessageSender,
            GroupInvitationDeclineStrategy groupInvitationDeclineStrategy
    ) {
        this.taskService = taskService;
        this.groupMessageSender = groupMessageSender;
        this.groupInvitationDeclineStrategy = groupInvitationDeclineStrategy;
    }

    public void declineInvitation(@NotNull Player player, @NotNull String inviterName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(inviterName);
        Preconditions.checkArgument(player.isConnected());

        if (player.getName().equalsIgnoreCase(inviterName)) {
            this.groupMessageSender.sendGroupMessage(player, new CannotDoThatGroupMessage());
            return;
        }

        UUID playerId = player.getUniqueId();
        
        this.groupInvitationDeclineStrategy.declineInvitation(playerId, inviterName)
                .orTimeout(10, TimeUnit.SECONDS)
                .exceptionally(throwable -> {
                    LOGGER.error("Failed to decline group invitation for player {}", playerId, throwable);
                    return GroupInvitationDeclineResult.INTERNAL_ERROR;
                })
                .thenAccept(result -> taskService.newSyncTask(() -> {
                    if (!player.isConnected()) {
                        return;
                    }

                    switch (result) {
                        case INTERNAL_ERROR ->
                                this.groupMessageSender.sendGroupMessage(player, new InternalErrorGroupMessage());
                        case NOT_INVITED ->
                                this.groupMessageSender.sendGroupMessage(player, new NotInvitedInGroupMessage());
                        case TARGET_NOT_FOUND ->
                                this.groupMessageSender.sendGroupMessage(player, new TargetNotFoundGroupMessage());
                        case SUCCESS ->
                                this.groupMessageSender.sendGroupMessage(player, new InvitationDeclineGroupMessage(inviterName));
                    }
                }).execute());
    }

}
