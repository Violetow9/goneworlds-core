package com.goneworlds.core.bukkit.group.invitation.cancel;

import com.goneworlds.core.bukkit.group.*;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.player.group.GroupInvitationCancelRequest;
import com.goneworlds.proto.astraeus.player.group.GroupServiceGrpc;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 19/09/2025
 */

public class GroupInvitationCancelService {
    private static final Logger LOGGER = LoggerFactory.getLogger(GroupInvitationCancelService.class);

    private final TaskService taskService;
    private final GrpcService grpcService;
    private final GroupServiceGrpc.GroupServiceBlockingStub blockingStub;
    private final GroupMessageSender groupMessageSender;

    @Inject
    public GroupInvitationCancelService(
            TaskService taskService,
            GrpcService grpcService,
            GroupServiceGrpc.GroupServiceBlockingStub blockingStub,
            GroupMessageSender groupMessageSender
    ) {
        this.taskService = taskService;
        this.grpcService = grpcService;
        this.blockingStub = blockingStub;
        this.groupMessageSender = groupMessageSender;
    }

    public void cancelInvitation(@NotNull Player player, @NotNull String inviteeName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(inviteeName);
        Preconditions.checkArgument(player.isConnected());

        GroupInvitationCancelRequest request = GroupInvitationCancelRequest.newBuilder()
                .setInviterId(player.getUniqueId().toString())
                .setInviteeName(inviteeName)
                .build();

        this.grpcService.run(() -> this.blockingStub.groupInvitationCancel(request))
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "Failed to cancel group invitation for player {} to invitee {}: {}",
                                player.getName(),
                                inviteeName,
                                throwable.getMessage()
                        );
                        return;
                    }

                    switch (response.getResponseCase()) {
                        case ERROR -> {
                            switch (response.getError().getErrorCase()) {
                                case NOT_IN_GROUP -> this.groupMessageSender.sendGroupMessage(
                                        player,
                                        new NotInGroupMessage()
                                );
                                case PLAYER_NOT_LEADER -> this.groupMessageSender.sendGroupMessage(
                                        player,
                                        new NotLeaderGroupMessage()
                                );
                                case NOT_INVITED -> this.groupMessageSender.sendGroupMessage(
                                        player,
                                        new TargetNotFoundGroupMessage()
                                );
                                case ERROR_NOT_SET -> this.groupMessageSender.sendGroupMessage(
                                        player,
                                        new InternalErrorGroupMessage()
                                );
                            }
                        }
                        case RESPONSE_NOT_SET -> {
                            LOGGER.error(
                                    "Received empty response when cancelling group invitation for player {} to invitee {}",
                                    player.getName(),
                                    inviteeName
                            );
                            this.groupMessageSender.sendGroupMessage(
                                    player,
                                    new InternalErrorGroupMessage()
                            );
                        }
                    }
                }).execute());
    }
}
