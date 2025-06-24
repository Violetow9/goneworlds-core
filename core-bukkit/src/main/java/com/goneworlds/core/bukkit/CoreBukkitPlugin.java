package com.goneworlds.core.bukkit;

import com.goneworlds.core.common.bootstrap.CoreBootstrapper;
import com.goneworlds.core.common.bootstrap.GuiceCoreBootstrapper;
import com.goneworlds.core.common.bootstrap.LoggingCoreBootstrapper;
import com.goneworlds.core.common.environment.CoreEnvironmentGuiceAdapter;
import com.goneworlds.core.common.environment.EnvPluginEnvironmentProvider;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Created by Violetow9 on 21/05/2025
 */

public abstract class CoreBukkitPlugin extends JavaPlugin {
    private @Nullable CoreBootstrapper bootstrapper;

    @Override
    public void onEnable() {
        this.bootstrapper = new LoggingCoreBootstrapper(
                new GuiceCoreBootstrapper(
                        new EnvPluginEnvironmentProvider(),
                        this.getEnvironmentAdapter()
                )
        );

        try {
            this.bootstrapper.start();
        } catch (Exception e) {
            this.getLogger().warning(String.format("Error while enabling Core-Bukkit plugin: %s", e.getMessage()));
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

    public abstract @NotNull CoreEnvironmentGuiceAdapter getEnvironmentAdapter();
}
