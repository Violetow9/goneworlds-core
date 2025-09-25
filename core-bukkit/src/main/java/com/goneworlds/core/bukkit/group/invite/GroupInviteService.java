package com.goneworlds.core.bukkit.group.invite;

import com.goneworlds.core.bukkit.group.*;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.player.group.GroupInviteRequest;
import com.goneworlds.proto.astraeus.player.group.GroupServiceGrpc;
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
    private final GrpcService grpcService;
    private final GroupServiceGrpc.GroupServiceBlockingStub blockingStub;
    private final GroupMessageSender groupMessageSender;

    @Inject
    public GroupInviteService(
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

    public void invite(@NotNull Player player, @NotNull String targetName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(targetName);
        Preconditions.checkArgument(player.isConnected());

        UUID playerId = player.getUniqueId();

        if (player.getName().equalsIgnoreCase(targetName)) {
            this.groupMessageSender.sendGroupMessage(player, new CannotDoThatGroupMessage());
            return;
        }

        GroupInviteRequest request = GroupInviteRequest.newBuilder()
                .setInviterId(player.getUniqueId().toString())
                .setInviteeName(targetName)
                .build();

        this.grpcService.run(() -> this.blockingStub.groupInvite(request))
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "An error occurred while trying to send a group invitation from player {} to target name {}",
                                playerId,
                                targetName,
                                throwable
                        );
                        this.groupMessageSender.sendGroupMessage(
                                player,
                                new InternalErrorGroupMessage()
                        );
                        return;
                    }

                    if (response.hasSuccess()) {
                        return;
                    }

                    if (response.hasError()) {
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
                        return;
                    }

                    LOGGER.error("No response set when player {} tried to invite target name {}", playerId, targetName);
                    this.groupMessageSender.sendGroupMessage(
                            player,
                            new InternalErrorGroupMessage()
                    );
                }).execute());
    }
}
