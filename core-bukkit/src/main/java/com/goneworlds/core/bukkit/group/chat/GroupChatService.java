package com.goneworlds.core.bukkit.group.chat;

import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.goneworlds.core.bukkit.group.InternalErrorGroupMessage;
import com.goneworlds.core.bukkit.group.NotInGroupMessage;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.player.group.GroupChatRequest;
import com.goneworlds.proto.astraeus.player.group.GroupServiceGrpc;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 19/09/2025
 */

public class GroupChatService {
    private static final Logger LOGGER = LoggerFactory.getLogger(GroupChatService.class);

    private final TaskService taskService;
    private final GrpcService grpcService;
    private final GroupServiceGrpc.GroupServiceBlockingStub blockingStub;
    private final GroupMessageSender groupMessageSender;

    @Inject
    public GroupChatService(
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

    public void sendChat(@NotNull Player player, @NotNull String message) {
        GroupChatRequest request = GroupChatRequest.newBuilder()
                .setPlayerId(player.getUniqueId().toString())
                .setMessage(message)
                .build();

        this.grpcService.run(() -> this.blockingStub.groupChat(request))
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "An error occurred while player {} was trying to send a group chat message",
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
                        return;
                    }

                    if (response.hasError() && response.getError().hasNotInGroup()) {
                        this.groupMessageSender.sendGroupMessage(
                                player,
                                new NotInGroupMessage()
                        );
                        return;
                    }

                    LOGGER.error(
                            "Received unknown response from group chat for player {}",
                            player.getUniqueId()
                    );
                    this.groupMessageSender.sendGroupMessage(
                            player,
                            new InternalErrorGroupMessage()
                    );
                }).execute());
    }
}
