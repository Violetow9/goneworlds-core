package com.goneworlds.core.daemon;

import com.goneworlds.core.bukkit.CoreBukkitCommonModule;
import com.goneworlds.core.bukkit.message.MessageBroadcaster;
import com.goneworlds.core.bukkit.message.ServerMessageBroadcaster;
import com.goneworlds.core.daemon.phase.PhaseCommonModule;
import com.goneworlds.core.daemon.scoreboard.ScoreboardModule;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import lombok.RequiredArgsConstructor;
import org.bukkit.Server;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

/**
 * Created by Violetow9 on 12/24/24
 */

@RequiredArgsConstructor
public class DaemonCommonModule extends AbstractModule {
    private final Plugin plugin;

    @Override
    protected void configure() {
        // Common modules
        install(new CoreBukkitCommonModule(this.plugin));

        // Game Modules
        install(new PhaseCommonModule());
        install(new ScoreboardModule());

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(DaemonGeneralListener.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public MessageBroadcaster provideMessageBroadcaster(
            Server server
    ) {
        return new ServerMessageBroadcaster(server);
    }
}
