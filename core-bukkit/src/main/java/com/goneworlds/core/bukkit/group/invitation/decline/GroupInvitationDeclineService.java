package com.goneworlds.core.bukkit.group.invitation.decline;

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

        this.groupInvitationDeclineStrategy.declineInvitation(player.getUniqueId(), inviterName)
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "An error occurred while trying to decline a group invitation for player {}",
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
                                new InvitationDeclineGroupMessage(inviterName)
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
                            "An unknown error occurred while trying to decline a group invitation for player {}",
                            player.getUniqueId()
                    );
                }).execute());
    }

}
