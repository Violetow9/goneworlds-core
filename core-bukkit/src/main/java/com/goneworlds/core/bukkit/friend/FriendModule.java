package com.goneworlds.core.bukkit.friend;

import com.goneworlds.core.bukkit.friend.add.FriendAddModule;
import com.goneworlds.core.bukkit.friend.connect.FriendConnectModule;
import com.goneworlds.core.bukkit.friend.disconnect.FriendDisconnectModule;
import com.goneworlds.core.bukkit.friend.list.FriendListModule;
import com.goneworlds.core.bukkit.friend.remove.FriendRemoveModule;
import com.goneworlds.core.bukkit.friend.request.FriendRequestModule;
import com.goneworlds.proto.astraeus.player.friend.FriendServiceGrpc;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import io.grpc.Channel;
import org.bukkit.command.Command;

/**
 * Created by Violetow9 on 14/09/2025
 */

public class FriendModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new FriendAddModule());
        install(new FriendListModule());
        install(new FriendRemoveModule());
        install(new FriendRequestModule());
        install(new FriendConnectModule());
        install(new FriendDisconnectModule());

        bind(FriendMessageSender.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Command.class)
                .addBinding()
                .to(FriendCommand.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public FriendServiceGrpc.FriendServiceBlockingStub provideFriendServiceStub(
            Channel channel
    ) {
        return FriendServiceGrpc.newBlockingStub(channel);
    }
}
