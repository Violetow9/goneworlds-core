package com.goneworlds.core.hermes.server.ping;

import com.goneworlds.core.hermes.server.playercount.GlobalPlayerCountService;
import com.google.inject.Inject;
import com.velocitypowered.api.event.proxy.ProxyPingEvent;
import com.velocitypowered.api.network.ProtocolVersion;
import com.velocitypowered.api.proxy.server.ServerPing;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 5/30/24
 */

public class ServerPingService {
    private final ServerMotd serverMotd;
    private final GlobalPlayerCountService playerCountService;
    private final ServerPingConfig serverPingConfig;
    private final ServerPingRepository serverPingRepository;

    @Inject
    public ServerPingService(GlobalPlayerCountService playerCountService,
                             ServerMotd serverMotd,
                             ServerPingConfig serverPingConfig,
                             ServerPingRepository serverPingRepository) {
        this.playerCountService = playerCountService;
        this.serverPingConfig = serverPingConfig;
        this.serverPingRepository = serverPingRepository;
        this.serverMotd = serverMotd;
    }

    public void ping(@NotNull ProxyPingEvent event) {
        ProtocolVersion playerProtocolVersion = event.getConnection().getProtocolVersion();

        ServerPing serverPing = this.serverPingRepository.getByProtocol(playerProtocolVersion).orElse(null);
        if (serverPing != null) {
            event.setPing(serverPing);
            return;
        }

        ServerPing.Version version = this.serverPingConfig.isSupported(playerProtocolVersion) ? event.getPing().getVersion() : this.serverPingConfig.version();

        serverPing = event.getPing().asBuilder()
                .version(version)
                .description(this.serverMotd.component())
                .clearSamplePlayers()
                .notModCompatible()
                .onlinePlayers(this.playerCountService.playerCount())
                .maximumPlayers(this.playerCountService.maximumPlayerCount())
                .build();

        event.setPing(serverPing);
        this.serverPingRepository.save(playerProtocolVersion, serverPing);
    }
}
