package com.goneworlds.core.hermes;

import com.goneworlds.core.common.bootstrap.CoreBootstrapException;
import com.goneworlds.core.common.bootstrap.CoreBootstrapper;
import com.goneworlds.core.common.bootstrap.GuiceCoreBootstrapper;
import com.goneworlds.core.common.bootstrap.LoggingCoreBootstrapper;
import com.goneworlds.core.common.environment.EnvPluginEnvironmentProvider;
import com.google.inject.Inject;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.event.proxy.ProxyShutdownEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.proxy.ProxyServer;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

/**
 * Created by Violetow9 (Paquito) on 31/03/2024
 */

@Plugin(
        id = "hermes",
        name = "Hermes",
        version = "1.0.0",
        description = "GoneWorlds proxy plugin core",
        authors = {"violetow9"}
)
public class HermesPlugin {
    private final ProxyServer server;
    private final Logger logger;

    private @Nullable CoreBootstrapper bootstrapper;

    @Inject
    public HermesPlugin(ProxyServer server, Logger logger) {
        this.server = server;
        this.logger = logger;
    }

    @Subscribe
    public void onStart(ProxyInitializeEvent event) {
        this.bootstrapper = new LoggingCoreBootstrapper(
                new GuiceCoreBootstrapper(
                        new EnvPluginEnvironmentProvider(),
                        new HermesGuiceAdapter(this, this.server)
                )
        );

        try {
            this.bootstrapper.start();
        } catch (CoreBootstrapException e) {
            this.logger.error("Error while enabling GoneWorlds Proxy Core: {}", e.getMessage());
            this.server.shutdown(Component.text("Shutting down due to an error"));
        }
    }

    @Subscribe
    public void onStop(ProxyShutdownEvent event) {
        if (this.bootstrapper == null) {
            return;
        }

        this.bootstrapper.stop();
    }
}
