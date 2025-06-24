package com.goneworlds.core.agora.match;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 09/01/2025
 */

public class MatchCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(MatchService.class).in(Singleton.class);
    }
}
