package com.goneworlds.core.bukkit.group.chat;

import com.goneworlds.core.bukkit.group.GroupCommandExecutor;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupChatCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GroupChatService.class).to(DefaultGroupChatService.class).in(Singleton.class);
        bind(GroupChatResultMapper.class).in(Singleton.class);

        MapBinder<String, GroupCommandExecutor> groupCommandExecutorMapBinder = MapBinder.newMapBinder(binder(), String.class, GroupCommandExecutor.class);
        groupCommandExecutorMapBinder.addBinding("chat").to(GroupChatCommandExecutor.class).in(Singleton.class);
    }
}
