package com.goneworlds.core.bukkit.group.invitation.decline;

import com.goneworlds.core.bukkit.group.CannotDoThatGroupMessage;
import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.goneworlds.core.bukkit.group.InternalErrorGroupMessage;
import com.goneworlds.core.bukkit.group.NotInvitedInGroupMessage;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.player.group.GroupInvitationDeclineRequest;
import com.goneworlds.proto.astraeus.player.group.GroupServiceGrpc;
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
    private final GrpcService grpcService;
    private final GroupServiceGrpc.GroupServiceBlockingStub blockingStub;
    private final GroupMessageSender groupMessageSender;

    @Inject
    public GroupInvitationDeclineService(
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

    public void declineInvitation(@NotNull Player player, @NotNull String inviterName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(inviterName);
        Preconditions.checkArgument(player.isConnected());

        if (player.getName().equalsIgnoreCase(inviterName)) {
            this.groupMessageSender.sendGroupMessage(player, new CannotDoThatGroupMessage());
            return;
        }

        GroupInvitationDeclineRequest request = GroupInvitationDeclineRequest.newBuilder()
                .setPlayerId(player.getUniqueId().toString())
                .setInviterName(inviterName)
                .build();

        this.grpcService.run(() -> this.blockingStub.groupInvitationDecline(request))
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

                    switch (response.getResponseCase()) {
                        case SUCCESS -> this.groupMessageSender.sendGroupMessage(
                                player,
                                new GroupInvitationDeclineMessage(inviterName, player.getName())
                        );
                        case ERROR -> {
                            switch (response.getError().getErrorCase()) {
                                case NOT_INVITED -> this.groupMessageSender.sendGroupMessage(
                                        player,
                                        new NotInvitedInGroupMessage()
                                );
                                case ERROR_NOT_SET -> this.groupMessageSender.sendGroupMessage(
                                        player,
                                        new InternalErrorGroupMessage()
                                );
                            }
                        }
                        case RESPONSE_NOT_SET -> {
                            LOGGER.error(
                                    "An unknown error occurred while trying to decline a group invitation for player {}",
                                    player.getUniqueId()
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
