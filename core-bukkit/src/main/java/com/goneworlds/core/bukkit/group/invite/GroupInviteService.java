package com.goneworlds.core.bukkit.group.invite;

import com.goneworlds.core.bukkit.group.*;
import com.goneworlds.core.bukkit.group.invitation.InvitationReceivedGroupMessage;
import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.proto.astraeus.group.InviteResponse;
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
    private final GroupRepository groupRepository;
    private final GroupMessageSender groupMessageSender;
    private final GroupInviteStrategy groupInviteStrategy;
    private final GroupInviteResponseMapper groupInviteResponseMapper;

    @Inject
    public GroupInviteService(
            TaskService taskService,
            PlayerAdapter playerAdapter,
            GroupRepository groupRepository,
            GroupMessageSender groupMessageSender,
            GroupInviteStrategy groupInviteStrategy,
            GroupInviteResponseMapper groupInviteResponseMapper
    ) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.groupRepository = groupRepository;
        this.groupMessageSender = groupMessageSender;
        this.groupInviteStrategy = groupInviteStrategy;
        this.groupInviteResponseMapper = groupInviteResponseMapper;
    }

    public void playerSendInvitation(@NotNull Player sender, @NotNull String targetName) {
        Preconditions.checkNotNull(sender);
        Preconditions.checkNotNull(targetName);
        Preconditions.checkArgument(sender.isConnected());

        UUID playerId = sender.getUniqueId();

        if (sender.getName().equalsIgnoreCase(targetName)) {
            this.groupMessageSender.sendGroupMessage(sender, new CannotInviteSelfGroupMessage());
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
                        case SUCCESS -> {
                            InviteResponse.Success success = response.getSuccess();
                            Group group = this.groupInviteResponseMapper.fromProtoSuccess(success);

                            this.groupRepository.save(playerId, group);
                            this.groupMessageSender.sendGroupMessage(
                                    sender,
                                    new SuccessfullyInvitedGroupMessage()
                            );
                        }
                        case ERROR -> {
                            InviteResponse.Error error = response.getError();
                            GroupInviteError inviteError = this.groupInviteResponseMapper.fromProtoError(error);
                            switch (inviteError) {
                                case TARGET_NOT_FOUND -> this.groupMessageSender.sendGroupMessage(
                                        sender,
                                        new TargetNotFoundGroupMessage()
                                );
                                case TARGET_ALREADY_INVITED -> this.groupMessageSender.sendGroupMessage(
                                        sender,
                                        new TargetAlreadyInvitedGroupMessage(targetName)
                                );
                                case GROUP_IS_FULL -> this.groupMessageSender.sendGroupMessage(
                                        sender,
                                        new AlreadyFullGroupMessage()
                                );
                                case TARGET_IN_GAME -> this.groupMessageSender.sendGroupMessage(
                                        sender,
                                        new TargetInGameGroupMessage()
                                );
                                case INTERNAL_ERROR -> this.groupMessageSender.sendGroupMessage(
                                        sender,
                                        new InternalErrorGroupMessage()
                                );
                            }
                        }
                        case RESPONSE_NOT_SET -> {
                            LOGGER.error("No response set when player {} tried to invite target name {}", playerId, targetName);
                            this.groupMessageSender.sendGroupMessage(
                                    sender,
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

    public void groupMemberInvitePlayer(@NotNull UUID playerId, @NotNull UUID inviterId, @NotNull String inviteeName) {
        Preconditions.checkNotNull(playerId);
        Preconditions.checkNotNull(inviterId);
        Preconditions.checkNotNull(inviteeName);

        Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
        Group group = this.groupRepository.getByPlayerId(playerId).orElseThrow();
        GroupMember inviterMember = group.getMember(inviterId).orElseThrow();

        this.groupMessageSender.sendGroupMessage(
                player,
                new MemberInviteGroupMessage(inviterMember.name(), inviteeName)
        );
    }
}
