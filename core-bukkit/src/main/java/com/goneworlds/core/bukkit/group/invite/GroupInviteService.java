package com.goneworlds.core.bukkit.group.invite;

import com.goneworlds.core.bukkit.group.*;
import com.goneworlds.core.bukkit.group.invitation.InvitationReceivedGroupMessage;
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
 * Created by Violetow9 on 1/14/25
 */

public class GroupInviteService {
    private static final Logger LOGGER = LoggerFactory.getLogger(GroupInviteService.class);

    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final GroupMessageSender groupMessageSender;
    private final GroupInviteStrategy groupInviteStrategy;

    @Inject
    public GroupInviteService(
            TaskService taskService,
            PlayerAdapter playerAdapter,
            GroupMessageSender groupMessageSender,
            GroupInviteStrategy groupInviteStrategy
    ) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.groupMessageSender = groupMessageSender;
        this.groupInviteStrategy = groupInviteStrategy;
    }

    public void playerSendInvitation(@NotNull Player player, @NotNull String targetName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(targetName);
        Preconditions.checkArgument(player.isConnected());

        UUID playerId = player.getUniqueId();

        if (player.getName().equalsIgnoreCase(targetName)) {
            this.groupMessageSender.sendGroupMessage(player, new CannotInviteSelfGroupMessage());
            return;
        }

        this.groupInviteStrategy.invite(playerId, targetName)
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "An error occurred while trying to send a group invitation from player {} to target name {}",
                                playerId,
                                targetName,
                                throwable
                        );
                        return;
                    }

                    switch (response.getResponseCase()) {
                        case SUCCESS -> this.groupMessageSender.sendGroupMessage(
                                player,
                                new SuccessfullyInvitedGroupMessage()
                        );
                        case ERROR -> {
                            GroupMessage message = switch (response.getError().getErrorCase()) {
                                case INVITER_IN_QUEUE -> new InviterInQueueGroupMessage();
                                case INVITER_IN_GAME -> new InviterInGameGroupMessage();
                                case INVITEE_IN_QUEUE -> new InviteeInQueueGroupMessage();
                                case INVITEE_IN_GAME -> new InviteeInGameGroupMessage();
                                case INVITEE_NOT_FOUND -> new TargetNotFoundGroupMessage();
                                case INVITEE_ALREADY_INVITED -> new TargetAlreadyInvitedGroupMessage(targetName);
                                case INVITEE_ALREADY_IN_GROUP -> new TargetAlreadyInGroupMessage();
                                case GROUP_IS_FULL -> new GroupIsFullGroupMessage();
                                case ERROR_NOT_SET -> new InternalErrorGroupMessage();
                            };
                            this.groupMessageSender.sendGroupMessage(player, message);
                        }
                        case RESPONSE_NOT_SET -> {
                            LOGGER.error("No response set when player {} tried to invite target name {}", playerId, targetName);
                            this.groupMessageSender.sendGroupMessage(
                                    player,
                                    new InternalErrorGroupMessage()
                            );
                        }
                    }
                }).execute());
    }

    public void playerReceiveInvitation(@NotNull UUID playerId, @NotNull String senderName) {
        Preconditions.checkNotNull(playerId);
        Preconditions.checkNotNull(senderName);

        Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();

        this.groupMessageSender.sendGroupMessage(player, new InvitationReceivedGroupMessage(senderName));
    }

    public void groupMemberInvitePlayer(@NotNull UUID playerId, @NotNull String inviterName, @NotNull String inviteeName) {
        Preconditions.checkNotNull(playerId);
        Preconditions.checkNotNull(inviterName);
        Preconditions.checkNotNull(inviteeName);

        Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();

        this.groupMessageSender.sendGroupMessage(
                player,
                new MemberInviteGroupMessage(inviterName, inviteeName)
        );
    }
}
