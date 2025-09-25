package com.goneworlds.core.bukkit.friend.request.decline;

import com.goneworlds.core.bukkit.friend.*;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.player.friend.FriendRequestDeclineRequest;
import com.goneworlds.proto.astraeus.player.friend.FriendServiceGrpc;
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

public class FriendRequestDeclineEventListener implements Listener {
    private static final Logger LOGGER = LoggerFactory.getLogger(FriendRequestDeclineEventListener.class);

    private final TaskService taskService;
    private final GrpcService grpcService;
    private final FriendServiceGrpc.FriendServiceBlockingStub blockingStub;
    private final FriendMessageSender friendMessageSender;

    @Inject
    public FriendRequestDeclineEventListener(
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
    public void onFriendRequestDecline(FriendRequestDeclineEvent event) {
        Player player = event.getPlayer();
        String targetName = event.getTargetName();

        if (player.getName().equalsIgnoreCase(targetName)) {
            this.friendMessageSender.sendFriendMessage(player, new CantDoThatFriendMessage());
            return;
        }

        FriendRequestDeclineRequest request = FriendRequestDeclineRequest.newBuilder()
                .setPlayerId(player.getUniqueId().toString())
                .setTargetName(targetName)
                .build();

        this.grpcService.run(() -> this.blockingStub.friendRequestDecline(request))
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "An error occurred while player {} was trying to decline friend {}",
                                player.getUniqueId(),
                                targetName,
                                throwable
                        );
                        return;
                    }

                    switch (response.getResponseCase()) {
                        case SUCCESS -> this.friendMessageSender.sendFriendMessage(
                                player,
                                new FriendDeclineSuccessMessage(targetName)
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
                                case CANNOT_DECLINE_SELF -> this.friendMessageSender.sendFriendMessage(
                                        player,
                                        new CantDoThatFriendMessage()
                                );
                                case ERROR_NOT_SET -> this.friendMessageSender.sendFriendMessage(
                                        player,
                                        new InternalErrorFriendMessage()
                                );
                            }
                        }
                        case RESPONSE_NOT_SET -> {
                            LOGGER.error(
                                    "Received unknown response while player {} was trying to decline friend {}: {}",
                                    player.getUniqueId(),
                                    targetName,
                                    response
                            );

                            this.friendMessageSender.sendFriendMessage(player, new InternalErrorFriendMessage());
                        }
                    }
                }).execute());
    }
}
