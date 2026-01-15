package com.goneworlds.core.bukkit.friend;

import com.goneworlds.core.bukkit.friend.add.FriendAddModule;
import com.goneworlds.core.bukkit.friend.connect.FriendConnectModule;
import com.goneworlds.core.bukkit.friend.disconnect.FriendDisconnectModule;
import com.goneworlds.core.bukkit.friend.list.FriendListModule;
import com.goneworlds.core.bukkit.friend.remove.FriendRemoveModule;
import com.goneworlds.core.bukkit.friend.request.FriendRequestModule;
import com.goneworlds.core.common.CoreEnvironment;
import com.goneworlds.proto.astraeus.player.friend.FriendServiceGrpc;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import io.grpc.Channel;
import lombok.RequiredArgsConstructor;
import org.bukkit.command.Command;

import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 14/09/2025
 */

@RequiredArgsConstructor
public class FriendModule extends AbstractModule {
    private final CoreEnvironment environment;

    @Override
    protected void configure() {
        install(new FriendAddModule(this.environment));
        install(new FriendListModule(this.environment));
        install(new FriendRemoveModule(this.environment));
        install(new FriendRequestModule());
        install(new FriendConnectModule(this.environment));
        install(new FriendDisconnectModule(this.environment));

        bind(FriendMessageSender.class);

        Multibinder.newSetBinder(binder(), Command.class)
                .addBinding()
                .to(FriendCommand.class);
    }

    @Provides
    @Singleton
    public FriendServiceGrpc.FriendServiceBlockingStub provideFriendServiceStub(
            Channel channel
    ) {
        return FriendServiceGrpc.newBlockingStub(channel)
                .withDeadlineAfter(30, TimeUnit.SECONDS);
    }
}
