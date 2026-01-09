package com.goneworlds.core.daemon;

import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.ProtocolManager;
import com.goneworlds.core.bukkit.CoreBukkitCommonModule;
import com.goneworlds.core.bukkit.message.MessageBroadcaster;
import com.goneworlds.core.bukkit.message.ServerMessageBroadcaster;
import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.goneworlds.core.daemon.cancel.CancelModule;
import com.goneworlds.core.daemon.phase.PhaseModule;
import com.goneworlds.core.daemon.rabbit.DaemonRabbitModule;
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
        install(new PhaseModule());
        install(new ScoreboardModule());
        install(new DaemonRabbitModule());
        install(new CancelModule());

        Multibinder.newSetBinder(binder(), Listener.class)
                .addBinding()
                .to(DaemonGeneralListener.class)
                .in(Singleton.class);

        Multibinder.newSetBinder(binder(), PostLoadTask.class)
                .addBinding()
                .to(DaemonLoadTask.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public MessageBroadcaster provideMessageBroadcaster(
            Server server
    ) {
        return new ServerMessageBroadcaster(server);
    }

    @Provides
    @Singleton
    public ProtocolManager provideProtocolManager() {
        return ProtocolLibrary.getProtocolManager();
    }
}
