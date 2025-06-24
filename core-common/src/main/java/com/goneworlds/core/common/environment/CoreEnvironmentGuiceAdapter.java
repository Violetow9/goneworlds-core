package com.goneworlds.core.common.environment;

import com.google.inject.Module;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 15/08/2024
 */

public interface CoreEnvironmentGuiceAdapter {
    @NotNull Module adaptModule(@NotNull CoreEnvironment coreEnvironment) throws IllegalStateException;
}
