package com.goneworlds.core.daemon;

import com.goneworlds.core.bukkit.CoreBukkitProductionModule;
import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.goneworlds.core.daemon.cancel.CancelProductionModule;
import com.goneworlds.core.daemon.phase.PhaseProductionModule;
import com.goneworlds.core.daemon.rabbit.DaemonRabbitModule;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import lombok.RequiredArgsConstructor;
import org.bukkit.plugin.Plugin;

/**
 * Created by Violetow9 on 12/24/24
 */

@RequiredArgsConstructor
public class DaemonProductionModule extends AbstractModule {
    private final Plugin plugin;

    @Override
    protected void configure() {
        // Common modules
        install(new CoreBukkitProductionModule());

        // Game modules
        install(new DaemonCommonModule(this.plugin));
        install(new DaemonRabbitModule());
        install(new PhaseProductionModule());
        install(new CancelProductionModule());

        Multibinder.newSetBinder(binder(), PostLoadTask.class)
                .addBinding()
                .to(DaemonLoadTask.class)
                .in(Singleton.class);
    }
}
