package com.goneworlds.core.hermes.server.ping;

import com.github.benmanes.caffeine.cache.Caffeine;
import com.goneworlds.core.hermes.listener.ProxyEventListener;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import com.velocitypowered.api.network.ProtocolVersion;
import com.velocitypowered.api.proxy.server.ServerPing;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;

import java.util.concurrent.TimeUnit;

/**
 * Created by Violetow9 on 01/12/2024
 */

public class ServerPingModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder.newSetBinder(binder(), Object.class, ProxyEventListener.class)
                .addBinding()
                .to(ServerPingEventListener.class)
                .in(Singleton.class);

        bind(ServerPingService.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public ServerPingConfig provideServerPingConfig() {
        ProtocolVersion lowestSupportedVersion = ProtocolVersion.getProtocolVersion(
                Integer.parseInt(System.getenv("LOWEST_SUPPORTED_VERSION"))
        );
        ProtocolVersion highestSupportedVersion = ProtocolVersion.getProtocolVersion(
                Integer.parseInt(System.getenv("HIGHEST_SUPPORTED_VERSION"))
        );
        ServerPing.Version version = new ServerPing.Version(
                highestSupportedVersion.getProtocol(),
                lowestSupportedVersion.getVersionIntroducedIn() + "-" + highestSupportedVersion.getMostRecentSupportedVersion()
        );
        return new ServerPingConfig(lowestSupportedVersion, highestSupportedVersion, version);
    }

    @Provides
    @Singleton
    public ServerPingRepository provideServerPingRepository() {
        return new CaffeineServerPingRepository(Caffeine.newBuilder()
                .maximumSize(ProtocolVersion.values().length)
                .expireAfterWrite(30, TimeUnit.SECONDS)
                .build()
        );
    }

    @Provides
    @Singleton
    public ServerMotd serverMotd(ServerPingConfig serverPingConfig) {
        Component component = Component.text()
                .append(Component.text("            "))
                .append(Component.text("GoneWorlds Network ", NamedTextColor.GREEN, TextDecoration.BOLD))
                .append(Component.text("[", NamedTextColor.GRAY))
                .append(Component.text(serverPingConfig.lowestSupportedVersion().getVersionIntroducedIn(), NamedTextColor.RED))
                .append(Component.text("-", NamedTextColor.GRAY))
                .append(Component.text(serverPingConfig.highestSupportedVersion().getMostRecentSupportedVersion(), NamedTextColor.RED))
                .append(Component.text("]", NamedTextColor.GRAY))
                .appendNewline()
                .append(Component.text("          "))
                .append(Component.text("BETA GAME UPDATE: ", NamedTextColor.BLUE, TextDecoration.BOLD))
                .append(Component.text("beta-1.0", NamedTextColor.GOLD))
                .build();

        return new ServerMotd(component);
    }
}
