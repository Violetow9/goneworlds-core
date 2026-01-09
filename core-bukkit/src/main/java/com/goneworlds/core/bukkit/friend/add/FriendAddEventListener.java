package com.goneworlds.core.bukkit.friend.add;

import com.goneworlds.core.bukkit.friend.*;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.player.friend.FriendAddRequest;
import com.goneworlds.proto.astraeus.player.friend.FriendServiceGrpc;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 18/09/2025
 */

@Singleton
public class FriendAddEventListener implements Listener {
    private static final Logger LOGGER = LoggerFactory.getLogger(FriendAddEventListener.class);

    private final TaskService taskService;
    private final GrpcService grpcService;
    private final FriendMessageSender friendMessageSender;
    private final FriendServiceGrpc.FriendServiceBlockingStub blockingStub;

    @Inject
    public FriendAddEventListener(
            TaskService taskService,
            GrpcService grpcService,
            FriendMessageSender friendMessageSender,
            FriendServiceGrpc.FriendServiceBlockingStub blockingStub
    ) {
        this.taskService = taskService;
        this.grpcService = grpcService;
        this.friendMessageSender = friendMessageSender;
        this.blockingStub = blockingStub;
    }

    @EventHandler
    public void onFriendAdd(FriendAddEvent event) {
        Player player = event.getPlayer();
        String targetName = event.getTargetName();

        if (player.getName().equalsIgnoreCase(targetName)) {
            this.friendMessageSender.sendFriendMessage(player, new CantDoThatFriendMessage());
            return;
        }

        FriendAddRequest request = FriendAddRequest.newBuilder()
                .setSenderId(player.getUniqueId().toString())
                .setTargetName(targetName)
                .build();

        this.grpcService.run(() -> this.blockingStub.friendAdd(request))
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "An error occurred while player {} was trying to add friend {}",
                                player.getUniqueId(),
                                targetName,
                                throwable
                        );
                        return;
                    }

                    switch (response.getResponseCase()) {
                        case SUCCESS -> this.friendMessageSender.sendFriendMessage(
                                player,
                                new FriendAddSuccessMessage(targetName)
                        );
                        case ERROR -> {
                            switch (response.getError().getErrorCase()) {
                                case IS_ALREADY_FRIEND -> this.friendMessageSender.sendFriendMessage(
                                        player,
                                        new TargetAlreadyFriendMessage(targetName)
                                );
                                case REQUEST_ALREADY_PENDING -> this.friendMessageSender.sendFriendMessage(
                                        player,
                                        new FriendRequestPendingMessage()
                                );
                                case CANNOT_ADD_SELF -> this.friendMessageSender.sendFriendMessage(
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
                                    "An error occurred while player {} was trying to add friend {}: response not set",
                                    player.getUniqueId(),
                                    targetName
                            );
                            this.friendMessageSender.sendFriendMessage(
                                    player,
                                    new InternalErrorFriendMessage()
                            );
                        }
                    }
                }).execute());

    }
}
