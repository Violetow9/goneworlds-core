package com.goneworlds.core.bukkit.group.leave;

import com.goneworlds.core.bukkit.group.GroupMessageSender;
import com.goneworlds.core.bukkit.group.GroupRepository;
import com.goneworlds.core.bukkit.group.InternalErrorGroupMessage;
import com.goneworlds.core.bukkit.group.NotInGroupMessage;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.player.group.GroupLeaveRequest;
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

public class GroupLeaveEventListener implements Listener {
    private static final Logger LOGGER = LoggerFactory.getLogger(GroupLeaveEventListener.class);

    private final TaskService taskService;
    private final GrpcService grpcService;
    private final GroupServiceGrpc.GroupServiceBlockingStub blockingStub;
    private final GroupRepository groupRepository;
    private final GroupMessageSender groupMessageSender;

    @Inject
    public GroupLeaveEventListener(
            TaskService taskService,
            GrpcService grpcService,
            GroupServiceGrpc.GroupServiceBlockingStub blockingStub,
            GroupRepository groupRepository,
            GroupMessageSender groupMessageSender
    ) {
        this.taskService = taskService;
        this.grpcService = grpcService;
        this.blockingStub = blockingStub;
        this.groupRepository = groupRepository;
        this.groupMessageSender = groupMessageSender;
    }

    @EventHandler
    public void onGroupLeave(GroupLeaveEvent event) {
        Player player = event.getPlayer();

        GroupLeaveRequest request = GroupLeaveRequest.newBuilder()
                .setPlayerId(player.getUniqueId().toString())
                .build();

        this.grpcService.run(() -> this.blockingStub.groupLeave(request))
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "An error occurred while player {} was trying to leave a group",
                                player.getUniqueId(),
                                throwable
                        );
                        return;
                    }

                    switch (response.getResponseCase()) {
                        case SUCCESS -> {
                            this.groupRepository.delete(player.getUniqueId());
                            this.groupMessageSender.sendGroupMessage(
                                    player,
                                    new GroupLeaveSuccessMessage()
                            );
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
                            LOGGER.error(
                                    "An unknown error occurred while player {} was trying to leave a group. Response: {}",
                                    player.getUniqueId(),
                                    response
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
