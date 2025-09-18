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
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class GroupChatEventListener implements Listener {
    private static final Logger LOGGER = LoggerFactory.getLogger(GroupChatEventListener.class);

    private final TaskService taskService;
    private final GrpcService grpcService;
    private final GroupServiceGrpc.GroupServiceBlockingStub blockingStub;
    private final GroupMessageSender groupMessageSender;

    @Inject
    public GroupChatEventListener(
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

    @EventHandler
    public void onGroupChat(GroupChatEvent event) {
        Player player = event.getPlayer();
        String message = event.getMessage();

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
                        return;
                    }

                    switch (response.getResponseCase()) {
                        case SUCCESS -> {
                        }
                        case ERROR -> {
                            switch (response.getError().getErrorCase()) {
                                case NOT_IN_GROUP -> this.groupMessageSender.sendGroupMessage(
                                        player,
                                        new NotInGroupMessage()
                                );
                                case ERROR_NOT_SET -> this.groupMessageSender.sendGroupMessage(
                                        player,
                                        new InternalErrorGroupMessage()
                                );
                            }
                        }
                        case RESPONSE_NOT_SET -> {
                            LOGGER.error("Received RESPONSE_NOT_SET from group chat strategy for player {}", player.getUniqueId());
                            this.groupMessageSender.sendGroupMessage(
                                    player,
                                    new InternalErrorGroupMessage()
                            );
                        }
                    }
                }).execute());
    }
}
