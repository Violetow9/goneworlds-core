package com.goneworlds.core.hermes;

import com.goneworlds.core.common.CoreProductionModule;
import com.goneworlds.core.hermes.bukkitserver.BukkitServerProductionModule;
import com.goneworlds.core.hermes.player.PlayerProductionModule;
import com.goneworlds.core.hermes.rabbit.ProxyRabbitModule;
import com.goneworlds.core.hermes.server.ProxyServerProductionModule;
import com.google.inject.AbstractModule;
import com.velocitypowered.api.proxy.ProxyServer;
import lombok.RequiredArgsConstructor;

/**
 * Created by Violetow9 on 12/24/24
 */

@RequiredArgsConstructor
public class HermesProductionModule extends AbstractModule {
    private final HermesPlugin hermesPlugin;
    private final ProxyServer proxyServer;

    @Override
    protected void configure() {
        // Common modules
        install(new CoreProductionModule());

        // Proxy modules
        install(new HermesCommonModule(this.hermesPlugin, this.proxyServer));
        install(new ProxyRabbitModule());
        install(new ProxyServerProductionModule());
        install(new BukkitServerProductionModule());
        install(new PlayerProductionModule());
    }
}
