package com.goneworlds.core.bukkit.group.join;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupJoinCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GroupJoinService.class).to(DefaultGroupJoinService.class).in(Singleton.class);
    }
}
