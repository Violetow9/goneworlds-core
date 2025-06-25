package com.goneworlds.core.bukkit.group.chat;

import com.goneworlds.core.bukkit.group.GroupCommandExecutor;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupChatModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GroupChatService.class)
                .in(Singleton.class);

        bind(GroupChatResultMapper.class)
                .in(Singleton.class);

        MapBinder.newMapBinder(binder(), String.class, GroupCommandExecutor.class);.addBinding("chat").to(GroupChatCommandExecutor.class).in(Singleton.class);
    }
}
