package com.goneworlds.core.hermes;

import com.goneworlds.core.common.CoreDevelopmentModule;
import com.goneworlds.core.hermes.bukkitserver.BukkitServerDevelopmentModule;
import com.goneworlds.core.hermes.player.PlayerDevelopmentModule;
import com.goneworlds.core.hermes.server.ProxyServerDevelopmentModule;
import com.google.inject.AbstractModule;
import com.velocitypowered.api.proxy.ProxyServer;
import lombok.RequiredArgsConstructor;

/**
 * Created by Violetow9 on 12/24/24
 */

@RequiredArgsConstructor
public class HermesDevelopmentModule extends AbstractModule {
    private final HermesPlugin hermesPlugin;
    private final ProxyServer proxyServer;

    @Override
    protected void configure() {
        // Common modules
        install(new CoreDevelopmentModule());

        // Proxy modules
        install(new HermesCommonModule(this.hermesPlugin, this.proxyServer));
        install(new ProxyServerDevelopmentModule());
        install(new BukkitServerDevelopmentModule());
        install(new PlayerDevelopmentModule());
    }
}
