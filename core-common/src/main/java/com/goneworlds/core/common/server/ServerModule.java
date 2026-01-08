package com.goneworlds.core.common.server;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 (Paquito) on 30/04/2024
 */

public class ServerModule extends AbstractModule {

    @Provides
    @Singleton
    @ServerId
    public String provideServerId() {
        return System.getenv("SERVER_ID");
    }
}
