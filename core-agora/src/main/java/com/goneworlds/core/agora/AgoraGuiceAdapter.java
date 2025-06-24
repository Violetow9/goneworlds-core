package com.goneworlds.core.agora;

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
public class AgoraGuiceAdapter implements CoreEnvironmentGuiceAdapter {
    private final Plugin plugin;

    @Override
    public @NotNull Module adaptModule(@NotNull CoreEnvironment coreEnvironment) throws IllegalStateException {
        return switch (coreEnvironment) {
            case PRODUCTION, PREPRODUCTION -> new AgoraProductionModule(this.plugin);
            case DEVELOPMENT -> new AgoraDevelopmentModule(this.plugin);
            default -> throw new IllegalStateException("Unexpected value: " + coreEnvironment);
        };
    }
}
