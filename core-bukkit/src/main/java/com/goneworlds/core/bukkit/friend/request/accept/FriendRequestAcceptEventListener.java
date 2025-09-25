package com.goneworlds.core.bukkit.friend.request.accept;

import com.goneworlds.core.bukkit.friend.*;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.player.friend.FriendRequestAcceptRequest;
import com.goneworlds.proto.astraeus.player.friend.FriendServiceGrpc;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 17/09/2025
 */

public class FriendRequestAcceptEventListener implements Listener {
    private static final Logger LOGGER = LoggerFactory.getLogger(FriendRequestAcceptEventListener.class);

    private final TaskService taskService;
    private final GrpcService grpcService;
    private final FriendServiceGrpc.FriendServiceBlockingStub blockingStub;
    private final FriendMessageSender friendMessageSender;

    @Inject
    public FriendRequestAcceptEventListener(
            TaskService taskService,
            GrpcService grpcService,
            FriendServiceGrpc.FriendServiceBlockingStub blockingStub,
            FriendMessageSender friendMessageSender
    ) {
        this.taskService = taskService;
        this.grpcService = grpcService;
        this.blockingStub = blockingStub;
        this.friendMessageSender = friendMessageSender;
    }

    @EventHandler
    public void onFriendAccept(FriendRequestAcceptEvent event) {
        Player player = event.getPlayer();
        String targetName = event.getTargetName();

        if (player.getName().equalsIgnoreCase(targetName)) {
            this.friendMessageSender.sendFriendMessage(player, new CantDoThatFriendMessage());
            return;
        }

        FriendRequestAcceptRequest request = FriendRequestAcceptRequest.newBuilder()
                .setPlayerId(player.getUniqueId().toString())
                .setTargetName(targetName)
                .build();

        this.grpcService.run(() -> this.blockingStub.friendRequestAccept(request))
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "An error occurred while player {} was trying to accept friend {}",
                                player.getUniqueId(),
                                targetName,
                                throwable
                        );
                        return;
                    }

                    switch (response.getResponseCase()) {
                        case SUCCESS -> this.friendMessageSender.sendFriendMessage(
                                player,
                                new FriendRequestAcceptSuccessMessage(targetName)
                        );
                        case ERROR -> {
                            switch (response.getError().getErrorCase()) {
                                case FRIEND_REQUEST_NOT_FOUND -> this.friendMessageSender.sendFriendMessage(
                                        player,
                                        new FriendRequestNotFoundMessage(targetName)
                                );
                                case IS_ALREADY_FRIEND -> this.friendMessageSender.sendFriendMessage(
                                        player,
                                        new TargetAlreadyFriendMessage(targetName)
                                );
                                case ERROR_NOT_SET -> this.friendMessageSender.sendFriendMessage(
                                        player,
                                        new InternalErrorFriendMessage()
                                );
                            }
                        }
                        case RESPONSE_NOT_SET -> {
                            LOGGER.error("No response set when player {} was trying to accept friend {}", player.getUniqueId(), targetName);
                            this.friendMessageSender.sendFriendMessage(
                                    player,
                                    new InternalErrorFriendMessage()
                            );
                        }
                    }
                }).execute());
    }
}
