package com.goneworlds.core.hermes.server.ping;

import com.google.inject.Inject;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyPingEvent;

/**
 * Created by Violetow9 (Paquito) on 5/30/24
 */

public class ServerPingEventListener {
    private final ServerPingService serverPingService;

    @Inject
    public ServerPingEventListener(ServerPingService serverPingService) {
        this.serverPingService = serverPingService;
    }

    @Subscribe
    public void onPing(ProxyPingEvent event) {
        this.serverPingService.ping(event);
    }
}
