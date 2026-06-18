package com.goneworlds.agora;

import com.goneworlds.core.bukkit.CoreBukkitPlugin;
import com.goneworlds.core.common.CoreEnvironment;
import com.google.inject.Module;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Objects;

/**
 * Created by Violetow9 (Paquito) on 31/03/2024
 */

public class AgoraPlugin extends CoreBukkitPlugin {
    private static final Logger LOGGER = LoggerFactory.getLogger(AgoraPlugin.class);

    @Override
    public @NotNull Module getPluginModule() {
        String pluginEnvironment = System.getenv(CoreEnvironment.ENVIRONMENT_VARIABLE);
        Objects.requireNonNull(pluginEnvironment, "PLUGIN_ENVIRONMENT environment variable is not set");

        CoreEnvironment environment = CoreEnvironment.fromString(pluginEnvironment).orElseThrow();
        LOGGER.info("Starting Agora plugin in {} environment", environment);
        return new AgoraModule(environment, this);
    }
}
