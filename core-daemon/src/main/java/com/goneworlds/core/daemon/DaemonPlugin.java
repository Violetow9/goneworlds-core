package com.goneworlds.core.daemon;

import com.goneworlds.core.bukkit.CoreBukkitPlugin;
import com.goneworlds.core.common.environment.CoreEnvironmentGuiceAdapter;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 02/06/2024
 */

public class DaemonPlugin extends CoreBukkitPlugin {

    @Override
    public @NotNull CoreEnvironmentGuiceAdapter getEnvironmentAdapter() {
        return new DaemonGuiceAdapter(this);
    }
}
