package com.goneworlds.core.hermes.server.ping;

import com.velocitypowered.api.network.ProtocolVersion;
import com.velocitypowered.api.proxy.server.ServerPing;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 12/01/2025
 */

public record ServerPingConfig(@NotNull ProtocolVersion lowestSupportedVersion,
                               @NotNull ProtocolVersion highestSupportedVersion,
                               @NotNull ServerPing.Version version) {

    public boolean isSupported(@NotNull ProtocolVersion version) {
        return version.noLessThan(this.lowestSupportedVersion) && version.noGreaterThan(this.highestSupportedVersion);
    }
}
