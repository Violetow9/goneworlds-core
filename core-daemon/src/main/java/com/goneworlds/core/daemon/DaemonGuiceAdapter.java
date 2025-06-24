package com.goneworlds.core.daemon;

import com.goneworlds.core.common.environment.CoreEnvironment;
import com.goneworlds.core.common.environment.CoreEnvironmentGuiceAdapter;
import com.google.inject.Module;
import lombok.RequiredArgsConstructor;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 15/08/2024
 */

@RequiredArgsConstructor
public class DaemonGuiceAdapter implements CoreEnvironmentGuiceAdapter {
    private final Plugin plugin;

    @Override
    public @NotNull Module adaptModule(@NotNull CoreEnvironment coreEnvironment) throws IllegalStateException {
        return switch (coreEnvironment) {
            case PRODUCTION, PREPRODUCTION -> new DaemonProductionModule(this.plugin);
            case DEVELOPMENT -> new DaemonDevelopmentModule(this.plugin);
            default -> throw new IllegalStateException("Unexpected value: " + coreEnvironment);
        };
    }
}
