package com.goneworlds.core.bukkit.friend.list;

import com.goneworlds.core.bukkit.friend.FriendMessageSender;
import com.goneworlds.core.bukkit.friend.InternalErrorFriendMessage;
import com.goneworlds.core.bukkit.scheduler.TaskService;
import com.goneworlds.core.common.grpc.GrpcService;
import com.goneworlds.proto.astraeus.player.friend.FriendListRequest;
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

public class FriendListEventListener implements Listener {
    private static final Logger LOGGER = LoggerFactory.getLogger(FriendListEventListener.class);

    private final TaskService taskService;
    private final GrpcService grpcService;
    private final FriendServiceGrpc.FriendServiceBlockingStub blockingStub;
    private final FriendListMapper friendListMapper;
    private final FriendMessageSender friendMessageSender;

    @Inject
    public FriendListEventListener(
            TaskService taskService,
            GrpcService grpcService,
            FriendServiceGrpc.FriendServiceBlockingStub blockingStub,
            FriendListMapper friendListMapper,
            FriendMessageSender friendMessageSender
    ) {
        this.taskService = taskService;
        this.grpcService = grpcService;
        this.blockingStub = blockingStub;
        this.friendListMapper = friendListMapper;
        this.friendMessageSender = friendMessageSender;
    }

    @EventHandler
    public void onFriendList(FriendListEvent event) {
        Player player = event.getPlayer();

        FriendListRequest request = FriendListRequest.newBuilder()
                .setPlayerId(player.getUniqueId().toString())
                .build();

        this.grpcService.run(() -> this.blockingStub.friendList(request))
                .orTimeout(10, TimeUnit.SECONDS)
                .whenCompleteAsync((response, throwable) -> this.taskService.newSyncTask(() -> {
                    if (throwable != null) {
                        LOGGER.error(
                                "An error occurred while player {} was trying to list their friends",
                                player.getUniqueId(),
                                throwable
                        );
                        return;
                    }

                    switch (response.getResponseCase()) {
                        case SUCCESS -> {
                            FriendList friendList = this.friendListMapper.fromProto(response.getSuccess().getPlayersList());
                            this.friendMessageSender.sendFriendMessage(player, new FriendListMessage(friendList));
                        }
                        case RESPONSE_NOT_SET -> {
                            LOGGER.error(
                                    "Received a RESPONSE_NOT_SET while player {} was trying to list their friends",
                                    player.getUniqueId()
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
