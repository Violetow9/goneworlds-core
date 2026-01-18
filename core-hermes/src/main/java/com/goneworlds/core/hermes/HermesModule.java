package com.goneworlds.core.hermes;

import com.goneworlds.core.common.CoreEnvironment;
import com.goneworlds.core.common.CoreModule;
import com.goneworlds.core.hermes.bukkitserver.BukkitServerModule;
import com.goneworlds.core.hermes.listener.ProxyEventListenerModule;
import com.goneworlds.core.hermes.player.PlayerModule;
import com.goneworlds.core.hermes.rabbit.ProxyRabbitModule;
import com.goneworlds.core.hermes.server.ProxyServerModule;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.velocitypowered.api.proxy.ProxyServer;
import lombok.RequiredArgsConstructor;

/**
 * Created by Violetow9 on 6/25/25
 */

@RequiredArgsConstructor
public class HermesModule extends AbstractModule {
    private final CoreEnvironment environment;
    private final HermesPlugin plugin;
    private final ProxyServer proxyServer;

    @Override
    protected void configure() {
        // Common modules
        install(new CoreModule(this.environment));

        // Proxy modules
        install(new BukkitServerModule());
        install(new ProxyEventListenerModule());
        install(new ProxyServerModule());
        install(new PlayerModule());
        install(new ProxyRabbitModule());
    }

    @Provides
    @Singleton
    public HermesPlugin provideProxyPlugin() {
        return this.plugin;
    }

    @Provides
    @Singleton
    public ProxyServer provideProxyServer() {
        return this.proxyServer;
    }
}
