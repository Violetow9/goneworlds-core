package com.goneworlds.core.bukkit.group.invitation.accept;

import com.goneworlds.core.bukkit.group.CannotDoThatGroupMessage;
import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.goneworlds.core.bukkit.group.InternalErrorGroupMessage;
import com.goneworlds.core.bukkit.group.NotInvitedInGroupMessage;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 18/01/2025
 */

public class GroupInvitationAcceptService {
    private static final Logger LOGGER = LoggerFactory.getLogger(GroupInvitationAcceptService.class);

    private final TaskService taskService;
    private final GroupMessageSender groupMessageSender;
    private final GroupInvitationAcceptStrategy groupInvitationAcceptStrategy;

    @Inject
    public GroupInvitationAcceptService(
            TaskService taskService,
            GroupMessageSender groupMessageSender,
            GroupInvitationAcceptStrategy groupInvitationAcceptStrategy
    ) {
        this.taskService = taskService;
        this.groupMessageSender = groupMessageSender;
        this.groupInvitationAcceptStrategy = groupInvitationAcceptStrategy;
    }

    public void acceptInvitation(@NotNull Player player, @NotNull String inviterName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(inviterName);
        Preconditions.checkArgument(player.isConnected());

        if (player.getName().equalsIgnoreCase(inviterName)) {
            this.groupMessageSender.sendGroupMessage(player, new CannotDoThatGroupMessage());
            return;
        }

        this.groupInvitationAcceptStrategy.acceptInvitation(player.getUniqueId(), inviterName)
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "An error occurred while trying to accept a group invitation for player {}",
                                player.getUniqueId(),
                                throwable
                        );
                        this.groupMessageSender.sendGroupMessage(
                                player,
                                new InternalErrorGroupMessage()
                        );
                        return;
                    }

                    if (response.hasSuccess()) {
                        this.groupMessageSender.sendGroupMessage(
                                player,
                                new InvitationAcceptGroupMessage(inviterName)
                        );
                        return;
                    }

                    if (response.hasError() && response.getError().hasNotInvited()) {
                        this.groupMessageSender.sendGroupMessage(
                                player,
                                new NotInvitedInGroupMessage()
                        );
                        return;
                    }

                    this.groupMessageSender.sendGroupMessage(
                            player,
                            new InternalErrorGroupMessage()
                    );
                    LOGGER.error(
                            "An unknown error occurred while trying to accept a group invitation for player {}",
                            player.getUniqueId()
                    );
                }).execute());
    }
}
