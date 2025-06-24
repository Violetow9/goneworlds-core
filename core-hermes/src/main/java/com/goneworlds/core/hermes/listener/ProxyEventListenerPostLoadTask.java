package com.goneworlds.core.hermes.listener;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.goneworlds.core.hermes.HermesPlugin;
import com.google.inject.Inject;
import com.velocitypowered.api.proxy.ProxyServer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Set;

/**
 * Created by Violetow9 (Paquito) on 01/04/2024
 */

public class ProxyEventListenerPostLoadTask implements PostLoadTask {
    private static final Logger LOGGER = LoggerFactory.getLogger(ProxyEventListenerPostLoadTask.class);

    private final HermesPlugin plugin;
    private final ProxyServer proxyServer;
    private final Set<Object> listeners;

    @Inject
    public ProxyEventListenerPostLoadTask(
            HermesPlugin plugin,
            ProxyServer proxyServer,
            @ProxyEventListener Set<Object> listeners
    ) {
        this.plugin = plugin;
        this.proxyServer = proxyServer;
        this.listeners = listeners;
    }

    @Override
    public void run() {
        LOGGER.info("Registering {} listeners", this.listeners.size());
        this.listeners.forEach(listener -> {
            LOGGER.info("Registering listener: {}", listener.getClass().getSimpleName());
            this.proxyServer.getEventManager().register(this.plugin, listener);
        });
    }
}
