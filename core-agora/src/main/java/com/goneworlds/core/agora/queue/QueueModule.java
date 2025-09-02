package com.goneworlds.core.agora.queue;

import com.goneworlds.core.agora.queue.join.QueueJoinModule;
import com.goneworlds.core.agora.queue.leave.QueueLeaveHotbarButtonAdapter;
import com.goneworlds.core.agora.queue.leave.QueueLeaveModule;
import com.goneworlds.core.bukkit.hotbar.HashMapHotbarAdapter;
import com.goneworlds.core.bukkit.hotbar.Hotbar;
import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonAdapter;
import com.goneworlds.proto.astraeus.matchmaking.lobby.queue.QueueServiceGrpc;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import io.grpc.Channel;

import java.util.Map;

/**
 * Created by Violetow9 on 12/24/24
 */

public class QueueModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(QueueMessageSender.class)
                .in(Singleton.class);

        bind(QueueRepository.class)
                .to(InMemoryQueueRepository.class)
                .in(Singleton.class);

        MapBinder<Integer, HotbarButtonAdapter> hotbarBinder = MapBinder.newMapBinder(
                binder(),
                Integer.class,
                HotbarButtonAdapter.class,
                QueueBinding.class
        );
        hotbarBinder.addBinding(8)
                .to(QueueLeaveHotbarButtonAdapter.class)
                .in(Singleton.class);

        install(new QueueJoinModule());
        install(new QueueLeaveModule());
    }

    @Provides
    @Singleton
    @QueueBinding
    public Hotbar provideQueueHotbar(@QueueBinding Map<Integer, HotbarButtonAdapter> buttons) {
        return Hotbar.of(new HashMapHotbarAdapter(buttons));
    }

    @Provides
    @Singleton
    public QueueServiceGrpc.QueueServiceBlockingStub provideQueueServiceBlockingStub(
            Channel channel
    ) {
        return QueueServiceGrpc.newBlockingStub(channel);
    }
}
