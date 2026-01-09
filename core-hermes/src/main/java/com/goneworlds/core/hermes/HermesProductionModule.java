package com.goneworlds.core.hermes;

import com.goneworlds.core.common.CoreCommonProductionModule;
import com.google.inject.AbstractModule;
import com.velocitypowered.api.proxy.ProxyServer;
import lombok.RequiredArgsConstructor;

/**
 * Created by Violetow9 on 09/01/2026
 */

@RequiredArgsConstructor
public class HermesProductionModule extends AbstractModule {
    private final HermesPlugin plugin;
    private final ProxyServer proxyServer;

    @Override
    protected void configure() {
        install(new CoreCommonProductionModule());
        install(new HermesCommonModule(this.plugin, this.proxyServer));
    }
}
