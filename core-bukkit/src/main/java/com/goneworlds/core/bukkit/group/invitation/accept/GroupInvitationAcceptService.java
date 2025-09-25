package com.goneworlds.core.bukkit.group.invitation.accept;

import com.goneworlds.core.bukkit.group.CannotDoThatGroupMessage;
import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.goneworlds.core.bukkit.group.InternalErrorGroupMessage;
import com.goneworlds.core.bukkit.group.NotInvitedInGroupMessage;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.player.group.GroupInvitationAcceptRequest;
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

public class GroupInvitationAcceptService {
    private static final Logger LOGGER = LoggerFactory.getLogger(GroupInvitationAcceptService.class);

    private final TaskService taskService;
    private final GrpcService grpcService;
    private final GroupServiceGrpc.GroupServiceBlockingStub blockingStub;
    private final GroupMessageSender groupMessageSender;

    @Inject
    public GroupInvitationAcceptService(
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

    public void acceptInvitation(@NotNull Player player, @NotNull String inviterName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(inviterName);
        Preconditions.checkArgument(player.isConnected());

        if (player.getName().equalsIgnoreCase(inviterName)) {
            this.groupMessageSender.sendGroupMessage(player, new CannotDoThatGroupMessage());
            return;
        }

        GroupInvitationAcceptRequest request = GroupInvitationAcceptRequest.newBuilder()
                .setPlayerId(player.getUniqueId().toString())
                .setInviterName(inviterName)
                .build();

        this.grpcService.run(() -> this.blockingStub.groupInvitationAccept(request))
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
                                new GroupInvitationAcceptMessage(inviterName)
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
