package com.goneworlds.core.bukkit.friend.remove;

import com.goneworlds.core.bukkit.friend.CantDoThatFriendMessage;
import com.goneworlds.core.bukkit.friend.FriendMessageSender;
import com.goneworlds.core.bukkit.friend.InternalErrorFriendMessage;
import com.goneworlds.core.bukkit.friend.TargetNotFriendMessage;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.player.friend.FriendRemoveRequest;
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

public class FriendRemoveEventListener implements Listener {
    private static final Logger LOGGER = LoggerFactory.getLogger(FriendRemoveEventListener.class);

    private final TaskService taskService;
    private final GrpcService grpcService;
    private final FriendServiceGrpc.FriendServiceBlockingStub blockingStub;
    private final FriendMessageSender friendMessageSender;

    @Inject
    public FriendRemoveEventListener(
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
    public void onFriendRemove(FriendRemoveEvent event) {
        Player player = event.getPlayer();
        String targetName = event.getTargetName();

        FriendRemoveRequest request = FriendRemoveRequest.newBuilder()
                .setPlayerId(player.getUniqueId().toString())
                .setTargetName(targetName)
                .build();

        this.grpcService.run(() -> this.blockingStub.friendRemove(request))
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "An error occurred while player {} was trying to remove friend {}",
                                player.getUniqueId(),
                                targetName,
                                throwable
                        );
                        return;
                    }

                    switch (response.getResponseCase()) {
                        case SUCCESS -> this.friendMessageSender.sendFriendMessage(
                                player,
                                new FriendRemoveSuccessMessage(targetName)
                        );
                        case ERROR -> {
                            switch (response.getError().getErrorCase()) {
                                case IS_NOT_FRIEND -> this.friendMessageSender.sendFriendMessage(
                                        player,
                                        new TargetNotFriendMessage(targetName)
                                );
                                case CANNOT_REMOVE_SELF -> this.friendMessageSender.sendFriendMessage(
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
                                    "An error occurred while player {} was trying to remove friend {}: response not set",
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
