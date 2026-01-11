package com.goneworlds.core.daemon.phase.ending;

import com.google.inject.AbstractModule;

/**
 * Created by Violetow9 on 10/01/2026
 */

public class EndingProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(EndingLobbyTeleporter.class).to(AstraeusEndingLobbyTeleporter.class);
    }
}
