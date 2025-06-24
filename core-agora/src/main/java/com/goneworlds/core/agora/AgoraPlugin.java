package com.goneworlds.core.agora;

import com.goneworlds.core.common.bootstrap.CoreBootstrapException;
import com.goneworlds.core.common.bootstrap.CoreBootstrapper;
import com.goneworlds.core.common.bootstrap.GuiceCoreBootstrapper;
import com.goneworlds.core.common.bootstrap.LoggingCoreBootstrapper;
import com.goneworlds.core.common.environment.EnvPluginEnvironmentProvider;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.Nullable;

/**
 * Created by Violetow9 (Paquito) on 31/03/2024
 */

public class AgoraPlugin extends JavaPlugin {
    private @Nullable CoreBootstrapper bootstrapper;

    @Override
    public void onEnable() {
        this.bootstrapper = new LoggingCoreBootstrapper(
                new GuiceCoreBootstrapper(
                        new EnvPluginEnvironmentProvider(),
                        new AgoraGuiceAdapter(this)
                )
        );

        try {
            this.bootstrapper.start();
        } catch (CoreBootstrapException e) {
            this.getLogger().warning(String.format("Error while enabling GoneWorlds Lobby Core: %s", e.getMessage()));
            this.getServer().shutdown();
        }
    }

    @Override
    public void onDisable() {
        if (this.bootstrapper == null) {
            return;
        }

        this.bootstrapper.stop();
    }
}
