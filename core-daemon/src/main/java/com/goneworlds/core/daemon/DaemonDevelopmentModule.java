package com.goneworlds.core.daemon;

import com.goneworlds.core.bukkit.CoreBukkitDevelopmentModule;
import com.goneworlds.core.daemon.phase.PhaseDevelopmentModule;
import com.google.inject.AbstractModule;
import lombok.RequiredArgsConstructor;
import org.bukkit.plugin.Plugin;

/**
 * Created by Violetow9 on 12/24/24
 */

@RequiredArgsConstructor
public class DaemonDevelopmentModule extends AbstractModule {
    private final Plugin plugin;

    @Override
    protected void configure() {
        // Common modules
        install(new CoreBukkitDevelopmentModule());

        // Game modules
        install(new DaemonCommonModule(this.plugin));
        install(new PhaseDevelopmentModule());
    }
}
