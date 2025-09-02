package com.goneworlds.core.agora.queue.leave;

import com.goneworlds.core.agora.hotbar.LobbyHotbar;
import com.goneworlds.core.agora.hotbar.LobbyHotbarBinding;
import com.goneworlds.core.bukkit.hotbar.HashMapHotbarAdapter;
import com.goneworlds.core.bukkit.hotbar.HotbarAdapter;
import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonAdapter;
import com.goneworlds.core.bukkit.hotbar.button.RightClickSuffixHotbarButtonAdapter;
import com.goneworlds.core.common.rabbitmq.consumer.RabbitMessageConsumer;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import com.google.inject.multibindings.ProvidesIntoMap;
import com.google.inject.name.Named;
import org.bukkit.event.Listener;

import java.util.Map;

/**
 * Created by Violetow9 on 12/24/24
 */

public class QueueLeaveModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(QueueLeaveStrategy.class)
                .to(AstraeusQueueLeaveStrategy.class)
                .in(Singleton.class);

        bind(QueueLeaveService.class)
                .in(Singleton.class);

        bind(QueueLeaveHotbarButtonAdapter.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, RabbitMessageConsumer.class)
                .addBinding("queue_entry_member_leave")
                .to(QueueEntryMemberLeaveRabbitConsumer.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(QueueLeaveEventListener.class)
                .in(Singleton.class);
    }

    @ProvidesIntoMap
    @Singleton
    @LobbyHotbarBinding(LobbyHotbar.IN_QUEUE)
    public HotbarAdapter provideInQueueHotbarAdapter(
            @Named("QUEUE") Map<Integer, HotbarButton> hotbarButtons
    ) {
        return new HashMapHotbarAdapter(hotbarButtons);
    }

    @Provides
    @Singleton
    @QueueLeaveHotbarButtonBinding
    public HotbarButtonAdapter provideQueueLeaveHotbarButton(
            QueueLeaveHotbarButtonAdapter queueLeaveHotbarButtonAdapter
    ) {
        return new RightClickSuffixHotbarButtonAdapter(
                queueLeaveHotbarButtonAdapter
        );
    }
}
