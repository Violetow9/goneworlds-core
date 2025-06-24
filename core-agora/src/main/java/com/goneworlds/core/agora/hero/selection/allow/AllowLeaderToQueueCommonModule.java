package com.goneworlds.core.agora.hero.selection.allow;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 1/9/25
 */

public class AllowLeaderToQueueCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(AllowLeaderToQueueService.class).to(DefaultAllowLeaderToQueueService.class).in(Singleton.class);
    }
}
