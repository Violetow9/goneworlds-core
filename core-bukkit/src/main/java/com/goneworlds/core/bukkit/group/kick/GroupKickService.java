package com.goneworlds.core.bukkit.group.kick;

import com.goneworlds.core.bukkit.group.*;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.player.group.GroupMemberKickRequest;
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

public class GroupKickService {
    private static final Logger LOGGER = LoggerFactory.getLogger(GroupKickService.class);

    private final TaskService taskService;
    private final GrpcService grpcService;
    private final GroupServiceGrpc.GroupServiceBlockingStub blockingStub;
    private final GroupMessageSender groupMessageSender;

    @Inject
    public GroupKickService(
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

    public void kick(@NotNull Player player, @NotNull String targetName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(targetName);
        Preconditions.checkArgument(player.isConnected());

        if (player.getName().equalsIgnoreCase(targetName)) {
            this.groupMessageSender.sendGroupMessage(player, new CannotDoThatGroupMessage());
            return;
        }

        GroupMemberKickRequest request = GroupMemberKickRequest.newBuilder()
                .setPlayerId(player.getUniqueId().toString())
                .setTargetName(targetName)
                .build();

        this.grpcService.run(() -> this.blockingStub.groupMemberKick(request))
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "An error occurred while player {} was trying to kick {}",
                                player.getUniqueId(),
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
                            case NOT_IN_GROUP -> new NotInGroupMessage();
                            case NOT_GROUP_LEADER -> new NotLeaderGroupMessage();
                            case TARGET_NOT_IN_GROUP -> new TargetNotInGroupMessage(targetName);
                            case ERROR_NOT_SET -> new InternalErrorGroupMessage();
                        };
                        this.groupMessageSender.sendGroupMessage(player, message);
                        return;
                    }

                    LOGGER.error("Received RESPONSE_NOT_SET from group kick strategy for player {}", player.getUniqueId());
                    this.groupMessageSender.sendGroupMessage(player, new InternalErrorGroupMessage());
                }).execute());
    }
}
