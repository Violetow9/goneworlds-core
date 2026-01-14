package com.goneworlds.core.daemon;

import com.goneworlds.core.bukkit.CoreBukkitProductionModule;
import com.goneworlds.core.daemon.cancel.CancelProductionModule;
import com.goneworlds.core.daemon.phase.PhaseProductionModule;
import com.google.inject.AbstractModule;
import lombok.RequiredArgsConstructor;
import org.bukkit.plugin.Plugin;

/**
 * Created by Violetow9 on 09/01/2026
 */

@RequiredArgsConstructor
public class DaemonProductionModule extends AbstractModule {
    private final Plugin plugin;

    @Override
    protected void configure() {
        install(new CoreBukkitProductionModule());

        install(new DaemonCommonModule(this.plugin));

        install(new CancelProductionModule());
        install(new PhaseProductionModule());
    }
}
