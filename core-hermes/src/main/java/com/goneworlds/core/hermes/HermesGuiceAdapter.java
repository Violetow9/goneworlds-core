package com.goneworlds.core.hermes;

import com.goneworlds.core.common.environment.CoreEnvironment;
import com.goneworlds.core.common.environment.CoreEnvironmentGuiceAdapter;
import com.google.inject.Module;
import com.velocitypowered.api.proxy.ProxyServer;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 15/08/2024
 */

@RequiredArgsConstructor
public class HermesGuiceAdapter implements CoreEnvironmentGuiceAdapter {
    private final HermesPlugin hermesPlugin;
    private final ProxyServer proxyServer;

    @Override
    public @NotNull Module adaptModule(@NotNull CoreEnvironment coreEnvironment) throws IllegalStateException {
        return switch (coreEnvironment) {
            case PRODUCTION, PREPRODUCTION -> new HermesProductionModule(this.hermesPlugin, this.proxyServer);
            case DEVELOPMENT -> new HermesDevelopmentModule(this.hermesPlugin, this.proxyServer);
            default -> throw new IllegalStateException("Unexpected value: " + coreEnvironment);
        };
    }
}
