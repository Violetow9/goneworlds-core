package com.goneworlds.core.daemon;

import com.goneworlds.core.bukkit.CoreBukkitPlugin;
import com.goneworlds.core.common.CoreEnvironment;
import com.google.inject.Module;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Objects;

/**
 * Created by Violetow9 (Paquito) on 02/06/2024
 */

public class DaemonPlugin extends CoreBukkitPlugin {
    private static final Logger LOGGER = LoggerFactory.getLogger(DaemonPlugin.class);

    @Override
    public @NotNull Module getPluginModule() {
        String pluginEnvironment = System.getenv(CoreEnvironment.ENVIRONMENT_VARIABLE);
        Objects.requireNonNull(pluginEnvironment, "PLUGIN_ENVIRONMENT environment variable is not set");

        CoreEnvironment environment = CoreEnvironment.fromString(pluginEnvironment).orElseThrow();
        LOGGER.info("Starting Daemon plugin in {} environment", environment);
        return new DaemonModule(environment, this);
    }
}
